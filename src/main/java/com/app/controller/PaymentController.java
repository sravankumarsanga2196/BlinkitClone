package com.app.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.app.dto.PaymentRequest;
import com.app.entity.Payment;
import com.app.service.PaymentService;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public Payment pay(
            @RequestBody PaymentRequest request
    ) {

        return paymentService.makePayment(request);
    }

    @PutMapping("/refund/{paymentId}")
    public Payment refund(
            @PathVariable Long paymentId
    ) {

        return paymentService.refundPayment(paymentId);
    }
}