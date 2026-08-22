package com.servicehub.paymentservice.client;

import com.servicehub.paymentservice.dto.BookingPaymentResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class BookingServiceClient {
    private final RestClient.Builder restClientBuilder;

    public BookingServiceClient(
            @Qualifier("loadBalancedRestClientBuilder")
            RestClient.Builder restClientBuilder) {
        this.restClientBuilder = restClientBuilder;
    }

    public BookingPaymentResponse getBookingDetails(Long bookingId) {
        return restClientBuilder.build()
                .get()
                .uri(
                        "http://booking-service/api/booking/{id}",
                        bookingId
                )
                .retrieve()
                .body(BookingPaymentResponse.class);
    }
}
