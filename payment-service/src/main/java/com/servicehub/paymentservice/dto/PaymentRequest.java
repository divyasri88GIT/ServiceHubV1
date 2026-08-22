package com.servicehub.paymentservice.dto;

import com.servicehub.paymentservice.enums.PaymentMethod;

public record PaymentRequest(
        Long bookingId,
        PaymentMethod method
) {
}
