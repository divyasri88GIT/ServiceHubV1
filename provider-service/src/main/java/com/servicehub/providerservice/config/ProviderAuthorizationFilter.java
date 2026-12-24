package com.servicehub.providerservice.config;

import com.servicehub.providerservice.entity.Provider;
import com.servicehub.providerservice.service.ProviderService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class ProviderAuthorizationFilter extends OncePerRequestFilter {

    private final ProviderService providerService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication instanceof JwtAuthenticationToken jwtAuth) {

            String auth0Id = jwtAuth.getToken().getSubject();

            Provider provider = providerService.getProviderByAuth0Id(auth0Id);

            if (provider == null) {
                response.sendError(
                        HttpServletResponse.SC_FORBIDDEN,
                        "Provider not found"
                );
                return;
            }

            request.setAttribute("provider", provider);
        }

        filterChain.doFilter(request, response);
    }
}