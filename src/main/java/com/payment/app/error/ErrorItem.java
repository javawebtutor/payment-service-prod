package com.payment.app.error;

public record ErrorItem(
        String code,
        String reasonCode,
        String message
) {}
