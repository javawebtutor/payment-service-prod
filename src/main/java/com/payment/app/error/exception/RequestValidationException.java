package com.payment.app.error.exception;

import java.util.List;

public class RequestValidationException extends RuntimeException {

    private final List<String> messages;

    public RequestValidationException(List<String> messages) {
        super("Request validation failed");
        this.messages = messages;
    }

    public List<String> messages() {
        return messages;
    }
}
