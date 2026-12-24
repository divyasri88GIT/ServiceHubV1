package com.servicehub.providerservice.service;

import com.servicehub.providerservice.dto.*;
import com.servicehub.providerservice.entity.Provider;
import org.springframework.cache.annotation.Cacheable;

import java.util.List;

public interface ProviderService {

    ProviderResponse createProvider(ProviderRequest request);

    ProviderResponse getProvider(Long id);

    List<ProviderResponse> getAllProviders();

    ProviderResponse updateProvider(Long id, ProviderRequest request);

    OfferingResponse assignService(Long providerId, OfferingRequest request);

    List<CategoryResponse> getServices(Long providerId);

    AvailabilityResponse createSlot(Long offeringId, AvailabilityRequest request);

    List<AvailabilityResponse> getSlotsByOffering(Long offeringId);

    AvailabilityResponse getSlot(Long slotId);

    Provider getProviderByAuth0Id(String auth0Id);
}
