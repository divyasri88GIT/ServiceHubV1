package com.servicehub.authservice.client;

import com.servicehub.authservice.dto.UserRegisterRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.HashMap;
import java.util.Map;

@Component
public class Auth0Client {

//    private final RestClient.Builder restClientBuilder;
//
//    @Value("${auth0.domain}")
//    private String auth0Domain;
//
//    @Value("${auth0.client-id}")
//    private String auth0ClientId;
//
//    public Auth0Client(
//            RestClient.Builder restClientBuilder) {
//        this.restClientBuilder = restClientBuilder;
//    }

    private final RestClient restClient;
    private final String auth0ClientId;

    public Auth0Client(
            RestClient.Builder restClientBuilder,
            @Value("${auth0.domain}") String auth0Domain,
            @Value("${auth0.client-id}") String auth0ClientId) {

        this.auth0ClientId = auth0ClientId;
        this.restClient = restClientBuilder
                .baseUrl("https://" + auth0Domain)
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
                .body(Map.class);

        if (response != null && response.containsKey("_id")) {
            return "auth0|" + response.get("_id");
        }

        throw new RuntimeException("Failed to register user in Auth0");
    }
}
