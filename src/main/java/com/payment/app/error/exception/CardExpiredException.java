package com.payment.app.error.exception;


import com.payment.app.enums.PaymentError;

public class CardExpiredException extends BusinessException {
    public CardExpiredException() {
        super(PaymentError.CARD_EXPIRED);
    }
}
