package com.servicehub.authservice.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import com.servicehub.authservice.dto.ProviderClientResponse;
import com.servicehub.authservice.dto.UserRegisterRequest;

import java.util.HashMap;
import java.util.Map;

@Component
public class ProviderServiceClient {

    private final RestClient restClient;

    public ProviderServiceClient(
            @Qualifier("loadBalancedRestClientBuilder")
            RestClient.Builder restClientBuilder) {

        // LoadBalanced RestClient ని Constructor లోనే ఒక్కసారి Build చేసుకుంటున్నాం
        this.restClient = restClientBuilder.baseUrl("http://provider-service")
                .build();
    }
    public ProviderClientResponse createProvider(UserRegisterRequest request, String auth0Id) {
        Map<String, Object> providerRequestBody = new HashMap<>();
        providerRequestBody.put("auth0Id", auth0Id);
        providerRequestBody.put("businessName", request.firstName());

        return this.restClient.post()
                .uri("/api/provider/")
                .body(providerRequestBody)
                .retrieve()
                .body(ProviderClientResponse.class);
    }
}
