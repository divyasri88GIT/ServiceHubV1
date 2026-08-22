package com.servicehub.paymentservice.mapper;

import com.servicehub.paymentservice.dto.PaymentResponse;
import com.servicehub.paymentservice.entity.Payment;

public interface PaymentMapper {
    PaymentResponse toResponse(Payment payment);
}
