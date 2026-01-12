package com.payment.app.headers;

public record PaymentRequestHeaders(
        String requestId,
        String clientId,
        String sessionId,
        String correlationId
) {}
