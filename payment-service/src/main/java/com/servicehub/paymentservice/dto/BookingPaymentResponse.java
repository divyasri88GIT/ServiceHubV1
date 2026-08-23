package com.servicehub.paymentservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public record BookingPaymentResponse(
        @JsonProperty("id") Long bookingId,
        Long customerId,
        Long providerId,
        @JsonProperty("totalPrice") BigDecimal totalAmount
) {
}
