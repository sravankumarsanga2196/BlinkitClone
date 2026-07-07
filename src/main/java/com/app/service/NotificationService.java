package com.app.service;


import lombok.RequiredArgsConstructor;

import org.springframework.mail.SimpleMailMessage;

import org.springframework.mail.javamail.JavaMailSender;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final JavaMailSender mailSender;

    public void sendOrderConfirmation(

            String toEmail,
            Long orderId

    ) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(toEmail);

        message.setSubject(
                "Order Confirmation"
        );

        message.setText(

                "Your order has been placed successfully. "
                        + "Order ID: " + orderId

        );

        mailSender.send(message);
    }
}