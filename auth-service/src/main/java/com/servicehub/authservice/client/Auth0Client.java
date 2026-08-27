package com.servicehub.authservice.client;

import com.servicehub.authservice.dto.LoginRequest;
import com.servicehub.authservice.dto.LoginResponse;
import com.servicehub.authservice.dto.UserRegisterRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.HashMap;
import java.util.Map;

@Component
public class Auth0Client {

    private final RestClient restClient;
    private final String auth0ClientId;
    private final String clientSecret;
    private final String audience;

    // అన్ని Properties ని Constructor Injection ద్వారా మాత్రమే తీసుకుంటున్నాం (Clean & Safe)
    public Auth0Client(
            RestClient.Builder restClientBuilder,
            @Value("${auth0.domain}") String auth0Domain,
            @Value("${auth0.client-id}") String auth0ClientId,
            @Value("${auth0.client-secret}") String clientSecret,
            @Value("${auth0.audience}") String audience) {

        this.auth0ClientId = auth0ClientId;
        this.clientSecret = clientSecret;
        this.audience = audience;

        String baseUrl = auth0Domain.startsWith("http") ? auth0Domain : "https://" + auth0Domain;

        this.restClient = restClientBuilder
                .baseUrl(baseUrl)
                .defaultHeader("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    public String createUserInAuth0(UserRegisterRequest request) {

        Map<String, Object> auth0Body = new HashMap<>();
        auth0Body.put("client_id", auth0ClientId);
        auth0Body.put("email", request.email());
        auth0Body.put("password", request.password());
        auth0Body.put("connection", "Username-Password-Authentication");

        Map response = restClient.post()
                .uri("/dbconnections/signup")
                .body(auth0Body)
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {});

        if (response != null && response.containsKey("_id")) {
            return "auth0|" + response.get("_id");
        }

        throw new RuntimeException("Failed to register user in Auth0");
    }

    public LoginResponse auth0Login(LoginRequest request) {

        Map<String, Object> auth0Body = new HashMap<>();
//        auth0Body.put("grant_type", "http://auth0.com/oauth/grant-type/password-realm");
        auth0Body.put("grant_type", "password");
        auth0Body.put("username", request.email());
        auth0Body.put("password", request.password());

        auth0Body.put("client_id", auth0ClientId);
        auth0Body.put("client_secret", clientSecret);
        auth0Body.put("audience", audience);

        auth0Body.put("scope", "openid profile email");
        auth0Body.put("connection", "Username-Password-Authentication");
//        auth0Body.put("realm", "Username-Password-Authentication");

        return restClient.post()
                .uri("/oauth/token")
                .body(auth0Body)
                .retrieve()
                .body(LoginResponse.class);

    }
}
