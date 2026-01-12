package com.payment.app.enums;

import org.springframework.http.HttpStatus;

public enum PaymentError {

    BAD_REQUEST(HttpStatus.BAD_REQUEST, "badRequest", "API request is invalid"),

    INSUFFICIENT_FUNDS(HttpStatus.PAYMENT_REQUIRED, "insufficientFunds", "Insufficient funds"),
    CARD_EXPIRED(HttpStatus.UNPROCESSABLE_ENTITY, "cardExpired", "Card expired"),

    DOWNSTREAM_TIMEOUT(HttpStatus.GATEWAY_TIMEOUT, "downstreamTimeout", "Downstream timeout"),
    DOWNSTREAM_FAILURE(HttpStatus.BAD_GATEWAY, "downstreamFailure", "Downstream failure"),

    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "internalServerError", "Internal server error");

    private final HttpStatus httpStatus;
    private final String reasonCode;
    private final String defaultMessage;

    PaymentError(HttpStatus httpStatus, String reasonCode, String defaultMessage) {
        this.httpStatus = httpStatus;
        this.reasonCode = reasonCode;
        this.defaultMessage = defaultMessage;
    }

    public HttpStatus httpStatus() { return httpStatus; }
    public String reasonCode() { return reasonCode; }
    public String defaultMessage() { return defaultMessage; }
}
