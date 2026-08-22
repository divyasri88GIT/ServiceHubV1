package com.servicehub.paymentservice.controller;

import com.servicehub.paymentservice.dto.PaymentRequest;
import com.servicehub.paymentservice.dto.PaymentResponse;
import com.servicehub.paymentservice.dto.UpdateStatusRequest;
import com.servicehub.paymentservice.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment-service/api")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/payment")
    public ResponseEntity<PaymentResponse> initiatePayment(@Valid @RequestBody PaymentRequest request) {
        PaymentResponse response = paymentService.initiatePayment(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PatchMapping("/payment/{id}")
    public ResponseEntity<PaymentResponse> updatePaymentStatus(@PathVariable Long id,
            @Valid @RequestBody UpdateStatusRequest request) {
        return ResponseEntity.ok(paymentService.updatePaymentStatus(request, id));
    }

    @GetMapping("/payment/{id}")
    public ResponseEntity<PaymentResponse> getPaymentDetailsByPaymentId(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.getPaymentDetailsByPaymentId(id));
    }

    @GetMapping("/payment/booking/{bookingId}")
    public ResponseEntity<PaymentResponse> getPaymentDetailsByBookingId(@PathVariable Long bookingId) {
        return ResponseEntity.ok(paymentService.getPaymentDetailsByBookingId(bookingId));
    }

}
