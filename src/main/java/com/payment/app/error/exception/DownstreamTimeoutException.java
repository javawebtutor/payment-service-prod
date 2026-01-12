package com.payment.app.error.exception;


import com.payment.app.enums.PaymentError;

public class DownstreamTimeoutException extends BusinessException {
    public DownstreamTimeoutException() {
        super(PaymentError.DOWNSTREAM_TIMEOUT);
    }
}
