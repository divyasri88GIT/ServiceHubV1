package com.servicehub.paymentservice.dto;

import java.math.BigDecimal;

public record BookingPaymentResponse(
        Long bookingId,
        Long customerId,
        Long providerId,
        BigDecimal totalAmount
) {
}
