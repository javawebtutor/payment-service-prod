package com.payment.app.service;

import com.payment.app.dto.PaymentRequest;
import com.payment.app.dto.PaymentResult;
import com.payment.app.enums.PaymentStatus;
import com.payment.app.error.exception.CardExpiredException;
import com.payment.app.error.exception.DownstreamFailureException;
import com.payment.app.error.exception.DownstreamTimeoutException;
import com.payment.app.error.exception.InsufficientFundsException;
import com.payment.app.error.exception.RequestValidationException;
import com.payment.app.validation.PaymentRequestValidator;
import org.springframework.stereotype.Service;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;

import java.util.List;
import java.util.UUID;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRequestValidator requestValidator;

    public PaymentServiceImpl(PaymentRequestValidator requestValidator) {
        this.requestValidator = requestValidator;
    }

    @Override
    public PaymentResult createPayment(PaymentRequest request) {

        // STRICT: validate request body in service layer
        Errors errors = new BeanPropertyBindingResult(request, "paymentRequest");
        requestValidator.validate(request, errors);

        if (errors.hasErrors()) {
            List<String> messages = errors.getFieldErrors().stream()
                    .map(fe -> fe.getField() + ": " + (fe.getDefaultMessage() == null ? "invalid" : fe.getDefaultMessage()))
                    .toList();
            throw new RequestValidationException(messages);
        }

        // Simulated business scenarios (replace with real downstream call mapping)
        if (request.amount() > 100000) {
            throw new InsufficientFundsException();
        }
        if (request.cardNumber().endsWith("0000")) {
            throw new CardExpiredException();
        }

        // Simulated downstream timeout
        if (request.amount() == 504) {
            throw new DownstreamTimeoutException();
        }

        // Simulated downstream failure
        if (request.amount() == 502) {
            throw new DownstreamFailureException();
        }


        return new PaymentResult(UUID.randomUUID(), PaymentStatus.SUCCESS);
    }
}
