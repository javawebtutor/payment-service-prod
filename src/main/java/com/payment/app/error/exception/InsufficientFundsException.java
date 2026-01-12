package com.payment.app.error.exception;


import com.payment.app.enums.PaymentError;

public class InsufficientFundsException extends BusinessException {
    public InsufficientFundsException() {
        super(PaymentError.INSUFFICIENT_FUNDS);
    }
}
