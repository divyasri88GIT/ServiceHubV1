package com.servicehub.paymentservice.mapper;

import com.servicehub.paymentservice.dto.PaymentResponse;
import com.servicehub.paymentservice.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    @Mapping(source = "paymentStatus", target = "status")
    @Mapping(source = "paymentMethod", target = "method")
    PaymentResponse toResponse(Payment payment);
}
