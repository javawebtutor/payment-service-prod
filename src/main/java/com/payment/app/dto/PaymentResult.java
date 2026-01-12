package com.payment.app.dto;


import com.payment.app.enums.PaymentStatus;

import java.util.UUID;

public record PaymentResult(UUID paymentId, PaymentStatus status) {}

