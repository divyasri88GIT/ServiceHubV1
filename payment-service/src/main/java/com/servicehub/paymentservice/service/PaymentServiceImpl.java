package com.servicehub.paymentservice.service;

import com.servicehub.paymentservice.client.BookingServiceClient;
import com.servicehub.paymentservice.dto.BookingPaymentResponse;
import com.servicehub.paymentservice.dto.PaymentRequest;
import com.servicehub.paymentservice.dto.PaymentResponse;
import com.servicehub.paymentservice.dto.UpdateStatusRequest;
import com.servicehub.paymentservice.entity.Payment;
import com.servicehub.paymentservice.enums.PaymentStatus;
import com.servicehub.paymentservice.mapper.PaymentMapper;
import com.servicehub.paymentservice.repository.PaymentRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PaymentServiceImpl implements PaymentService{

    private final BookingServiceClient bookingServiceClient;
    private final PaymentMapper paymentMapper;
    private final PaymentRepository paymentRepository;

    @Override
    @Transactional
    public PaymentResponse initiatePayment(PaymentRequest request) {

        if (paymentRepository.existsByBookingId(request.bookingId())) {
            throw new IllegalStateException("Payment already initiated or completed for bookingId: " + request.bookingId());
        }

        BookingPaymentResponse bookingPaymentResponse = bookingServiceClient
                .getBookingDetails(request.bookingId());

        if(bookingPaymentResponse == null){
            throw new RuntimeException("Booking Not Found");
        }

        Payment payment = new Payment();

        payment.setBookingId(bookingPaymentResponse.bookingId());
        payment.setTotalAmount(bookingPaymentResponse.totalAmount());
        payment.setPaymentStatus(PaymentStatus.PENDING);
        payment.setPaymentMethod(request.method());

        paymentRepository.save(payment);

        return paymentMapper.toResponse(payment);

    }

    @Override
    @Transactional
    public PaymentResponse updatePaymentStatus(UpdateStatusRequest request, Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment Details not Found"));

        payment.setPaymentStatus(request.status());

        return paymentMapper.toResponse(payment);
    }

    @Override
    public PaymentResponse getPaymentDetailsByPaymentId(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment Details not Found"));

        return paymentMapper.toResponse(payment);
    }

    @Override
    public PaymentResponse getPaymentDetailsByBookingId(Long id) {
        Payment payment = paymentRepository.findByBookingId(id)
                .orElseThrow(() -> new RuntimeException("Payment Details not Found"));

        return paymentMapper.toResponse(payment);
    }
}
