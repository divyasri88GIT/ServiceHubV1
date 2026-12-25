pipeline {
    agent any

    // 1. Parameterized Build: ఒకే file తో ఏ microservice నైనా build చేయవచ్చు
    parameters {
        choice(
            name: 'SERVICE_NAME',
            choices: ['auth-service', 'provider-service', 'booking-service', 'payment-service', 'gateway-service', 'discovery-service', 'config-server'],
            description: 'Choose microservice to Build & Deploy'
        )
        booleanParam(
            name: 'SKIP_TESTS',
            defaultValue: false,
            description: 'Skip unit tests?'
        )
    }

    environment {
        K8S_NAMESPACE = "servicehub-dev"
        IMAGE_TAG     = "${env.BUILD_NUMBER}"
    }

    options {
        timeout(time: 15, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        // 2. Parallel Stages: Build/Test మరియు Static/Config checks ఒకేసారి
        stage('Build & Quality Checks') {
            parallel {
                stage('Maven Build & Test') {
                    steps {
                        dir("${params.SERVICE_NAME}") {    
      
				sh """
   				 set -e
   				 if [ -f "./.mvn/wrapper/maven-wrapper.properties" ]; then
       				   chmod +x ./mvnw
       				   MVN_CMD="./mvnw"
   				 else
   			           MVN_CMD="mvn"
   				 fi

  				 if [ "${params.SKIP_TESTS}" = "true" ]; then
       				   \$MVN_CMD clean package -DskipTests
  			         else
                                   \$MVN_CMD clean package
  				 fi
                            """
                        }
                    }
                }
                stage('Static / Config Check') {
                    steps {
                        dir("${params.SERVICE_NAME}") {
                            echo "Running lint/config validation for ${params.SERVICE_NAME}..."
                        }
                    }
                }
            }
        }

        // 3. Credentials Binding: Docker Hub secrets
        stage('Docker Build & Push') {
            steps {
                dir("${params.SERVICE_NAME}") {
                    withCredentials([usernamePassword(
                        credentialsId: 'dockerhub-creds',
                        usernameVariable: 'DOCKER_USER',
                        passwordVariable: 'DOCKER_PASS'
                    )]) {
                        script {
                            def shortName = params.SERVICE_NAME.replace('-service', '').replace('-server', '')
                            env.FULL_IMAGE_NAME = "${DOCKER_USER}/servicehub-${shortName}:${env.IMAGE_TAG}"
                        }
                        sh '''
                            set -e
                            echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
                            docker build -t "$FULL_IMAGE_NAME" .
                            docker push "$FULL_IMAGE_NAME"
                        '''
                    }
                }
            }
        }

        // 4. Conditional Execution ('when') + 5. Manual Approval ('input' inside steps)
        stage('Deploy to Kubernetes') {
            when {
               expression {
        return env.BRANCH_NAME == 'main' ||
               env.GIT_BRANCH == 'main' ||
               env.GIT_BRANCH == 'origin/main' ||
               env.GIT_BRANCH?.endsWith('/main')
    }
            }
            steps {
                input message: "Deploy ${params.SERVICE_NAME}:${env.IMAGE_TAG} to ${env.K8S_NAMESPACE}?", ok: "Deploy"
                withCredentials([file(credentialsId: 'kubeconfig-dev', variable: 'KUBECONFIG')]) {
                    sh '''
                        set -e
                        kubectl set image deployment/"$SERVICE_NAME" \
                          "$SERVICE_NAME"="$FULL_IMAGE_NAME" \
                          -n "$K8S_NAMESPACE"
                        kubectl rollout status deployment/"$SERVICE_NAME" -n "$K8S_NAMESPACE"
                    '''
                }
            }
        }
    }

    // 6. Post Actions
    post {
        success {
            echo "${params.SERVICE_NAME} #${env.IMAGE_TAG} build & deploy Success!"
        }
        failure {
            echo "${params.SERVICE_NAME} #${env.IMAGE_TAG} Failed. Check Logs."
        }
        always {
            cleanWs()
        }
    }
}