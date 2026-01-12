package com.payment.app.service;


import com.payment.app.dto.PaymentRequest;
import com.payment.app.dto.PaymentResult;

public interface PaymentService {
    PaymentResult createPayment(PaymentRequest request);
}
