package com.payment.app.validation;

import com.payment.app.headers.PaymentHeaders;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import java.util.Map;

@Component
public class PaymentHeaderValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return Map.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        ValidationUtils.rejectIfEmptyOrWhitespace(
                errors, PaymentHeaders.X_REQUEST_ID, "required",
                PaymentHeaders.X_REQUEST_ID + " is required");

        ValidationUtils.rejectIfEmptyOrWhitespace(
                errors, PaymentHeaders.X_CLIENT_ID, "required",
                PaymentHeaders.X_CLIENT_ID + " is required");

        ValidationUtils.rejectIfEmptyOrWhitespace(
                errors, PaymentHeaders.X_SESSION_ID, "required",
                PaymentHeaders.X_SESSION_ID + " is required");

        ValidationUtils.rejectIfEmptyOrWhitespace(
                errors, PaymentHeaders.X_CORRELATION_ID, "required",
                PaymentHeaders.X_CORRELATION_ID + " is required");
    }
}
