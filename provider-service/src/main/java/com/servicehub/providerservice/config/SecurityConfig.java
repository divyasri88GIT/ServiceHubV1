package com.servicehub.providerservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.server.resource.web.authentication.BearerTokenAuthenticationFilter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Value("${auth0.audience}")
    private String audience;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, ProviderAuthorizationFilter providerAuthorizationFilter) throws Exception {
        http
                .csrf(csrf -> csrf.disable()
                )
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/api/provider/**").authenticated()
                        .anyRequest().permitAll()
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(Customizer.withDefaults())
                )
                .addFilterAfter(
                        providerAuthorizationFilter,
                        BearerTokenAuthenticationFilter.class);

        return http.build();

    }


    @Bean
    public JwtDecoder jwtDecoder(
            @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}") String issuerUri) {

            NimbusJwtDecoder jwtDecoder =
                    JwtDecoders.fromIssuerLocation(issuerUri);

            OAuth2TokenValidator<Jwt> withIssuer =
                    JwtValidators.createDefaultWithIssuer(issuerUri);

            OAuth2TokenValidator<Jwt> audienceValidator = jwt -> {
                if (jwt.getAudience().contains(audience)) {
                    return OAuth2TokenValidatorResult.success();
                }

                OAuth2Error error = new OAuth2Error(
                        "invalid_token",
                        "The required audience is missing",
                        null
                );

                return OAuth2TokenValidatorResult.failure(error);
            };

            OAuth2TokenValidator<Jwt> validator =
                    new DelegatingOAuth2TokenValidator<>(
                            withIssuer,
                            audienceValidator
                    );

            jwtDecoder.setJwtValidator(validator);

            return jwtDecoder;

    }
}
