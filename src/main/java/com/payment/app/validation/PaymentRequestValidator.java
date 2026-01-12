package com.payment.app.validation;

import com.payment.app.dto.PaymentRequest;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

@Component
public class PaymentRequestValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return PaymentRequest.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        PaymentRequest req = (PaymentRequest) target;

        // STRICT: No Bean Validation annotations, no fail-fast
        if (req.cardNumber() == null || req.cardNumber().isBlank()) {
            errors.rejectValue("cardNumber", "required", "cardNumber is required");
        } else {
            String digits = req.cardNumber().replaceAll("\\s+", "");
            if (!digits.matches("\\d{12,19}")) {
                errors.rejectValue("cardNumber", "invalid", "cardNumber must be 12 to 19 digits");
            }
        }

        if (Double.isNaN(req.amount()) || Double.isInfinite(req.amount())) {
            errors.rejectValue("amount", "invalid", "amount is invalid");
        } else if (req.amount() <= 0) {
            errors.rejectValue("amount", "invalid", "amount must be greater than 0");
        }
    }
}
