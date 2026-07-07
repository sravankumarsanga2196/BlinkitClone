package com.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.app.dto.PaymentRequest;
import com.app.entity.Order;
import com.app.entity.Payment;
import com.app.entity.PaymentStatus;
import com.app.repository.OrderRepository;
import com.app.repository.PaymentRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public Payment makePayment(
            PaymentRequest request
    ) {

        Order order = orderRepository.findById(
                request.getOrderId()
        ).orElseThrow();

        Payment payment = Payment.builder()
                .paymentId(UUID.randomUUID().toString())
                .order(order)
                .amount(request.getAmount())
                .status(PaymentStatus.SUCCESS)
                .build();

        return paymentRepository.save(payment);
    }

    public Payment refundPayment(Long paymentId) {

        Payment payment = paymentRepository.findById(
                paymentId
        ).orElseThrow();

        payment.setStatus(PaymentStatus.REFUNDED);

        return paymentRepository.save(payment);
    }
}