package com.servicehub.paymentservice.dto;

import com.servicehub.paymentservice.enums.PaymentStatus;

public record UpdateStatusRequest(
        Long id,
        PaymentStatus status) {
}
