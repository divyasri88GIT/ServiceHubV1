package com.servicehub.providerservice.dto;

public record ProviderRequest(
        String auth0Id,
        String businessName
) {
}
