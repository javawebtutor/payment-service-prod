package com.payment.app.error.exception;


import com.payment.app.enums.PaymentError;

public class DownstreamFailureException extends BusinessException {
    public DownstreamFailureException() {
        super(PaymentError.DOWNSTREAM_FAILURE);
    }
}
