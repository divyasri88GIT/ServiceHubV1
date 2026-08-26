package com.servicehub.authservice.dto;

public record ProviderClientResponse(Long id,
                                     String auth0Id,
                                     String businessName,
                                     String description,
                                     Integer experienceYears,
                                     Double rating,
                                     Boolean verified,
                                     Boolean active) {
}
