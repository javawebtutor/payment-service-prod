package com.payment.app.error.exception;


import com.payment.app.enums.PaymentError;

public abstract class BusinessException extends RuntimeException {

    private final PaymentError error;

    protected BusinessException(PaymentError error) {
        super(error.defaultMessage());
        this.error = error;
    }

    public PaymentError error() {
        return error;
    }
}
