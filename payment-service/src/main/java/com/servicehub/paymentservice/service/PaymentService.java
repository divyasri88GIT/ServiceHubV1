package com.servicehub.paymentservice.service;

import com.servicehub.paymentservice.dto.PaymentRequest;
import com.servicehub.paymentservice.dto.PaymentResponse;
import com.servicehub.paymentservice.dto.UpdateStatusRequest;

import java.util.List;
import java.util.Optional;

public interface PaymentService {

    PaymentResponse initiatePayment(PaymentRequest request);
    PaymentResponse updatePaymentStatus(UpdateStatusRequest request, Long id);
    PaymentResponse getPaymentDetailsByPaymentId(Long id);
    PaymentResponse getPaymentDetailsByBookingId(Long id);
//  List<PaymentResponse> getAllPaymentsByCustomerId(Long id);
}
