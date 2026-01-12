package com.payment.app.dto;

public record PaymentRequest(
        String cardNumber,
        double amount
) {}
