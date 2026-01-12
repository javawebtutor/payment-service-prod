package com.payment.app.dto;

import java.util.UUID;

public record PaymentResponse(
        UUID paymentId,
        String status
) {}
