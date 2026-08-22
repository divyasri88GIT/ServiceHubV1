package com.servicehub.paymentservice.dto;

import com.servicehub.paymentservice.enums.PaymentMethod;
import com.servicehub.paymentservice.enums.PaymentStatus;

import java.math.BigDecimal;

public record PaymentResponse(
        Long id,
        Long bookingId,
        BigDecimal totalAmount,
        PaymentStatus status,
        PaymentMethod method
) {
}
