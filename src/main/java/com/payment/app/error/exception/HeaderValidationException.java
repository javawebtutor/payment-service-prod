package com.payment.app.error.exception;

import java.util.List;

public class HeaderValidationException extends RuntimeException {

    private final List<String> messages;

    public HeaderValidationException(List<String> messages) {
        super("Header validation failed");
        this.messages = messages;
    }

    public List<String> messages() {
        return messages;
    }
}
