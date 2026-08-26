package com.servicehub.bookingservice.client;

import com.servicehub.bookingservice.dto.AvailabilitySlotResponse;
import com.servicehub.bookingservice.dto.OfferingResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

package com.servicehub.authservice.client;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class ProviderServiceClient {

    private final RestClient restClient;

    public ProviderServiceClient(
            @Qualifier("loadBalancedRestClientBuilder")
            RestClient.Builder restClientBuilder) {

        // LoadBalanced RestClient ని Constructor లోనే ఒక్కసారి Build చేసుకుంటున్నాం
        this.restClient = restClientBuilder
                .baseUrl("http://provider-service")
                .build();
    }

    public OfferingResponse getOffering(Long offeringId) {
        return this.restClient.get()
                .uri("/api/provider/{offeringId}/offering", offeringId)
                .retrieve()
                .body(OfferingResponse.class);
    }

    public AvailabilitySlotResponse getSlot(Long slotId) {
        return this.restClient.get()
                .uri("/api/provider/{slotId}/slot", slotId)
                .retrieve()
                .body(AvailabilitySlotResponse.class);
    }
}