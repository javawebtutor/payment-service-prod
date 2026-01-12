package com.payment.app.error.exception;

import com.payment.app.enums.PaymentError;
import com.payment.app.error.ErrorItem;
import com.payment.app.error.ErrorResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(HeaderValidationException.class)
    public ResponseEntity<ErrorResponse> handleHeaderValidation(HeaderValidationException ex) {
        return buildMultiple(PaymentError.BAD_REQUEST, ex.messages());
    }

    @ExceptionHandler(RequestValidationException.class)
    public ResponseEntity<ErrorResponse> handleRequestValidation(RequestValidationException ex) {
        return buildMultiple(PaymentError.BAD_REQUEST, ex.messages());
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusiness(BusinessException ex) {
        PaymentError err = ex.error();
        return ResponseEntity.status(err.httpStatus())
                .body(new ErrorResponse(List.of(new ErrorItem(
                        String.valueOf(err.httpStatus().value()),
                        err.reasonCode(),
                        err.defaultMessage()
                ))));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnknown(Exception ex) {
        // log internal details; never leak Spring default errors
        log.error("Unhandled exception", ex);

        PaymentError err = PaymentError.INTERNAL_ERROR;
        return ResponseEntity.status(err.httpStatus())
                .body(new ErrorResponse(List.of(new ErrorItem(
                        String.valueOf(err.httpStatus().value()),
                        err.reasonCode(),
                        err.defaultMessage()
                ))));
    }

    private ResponseEntity<ErrorResponse> buildMultiple(PaymentError err, List<String> messages) {
        List<ErrorItem> items = messages.stream()
                .map(msg -> new ErrorItem(
                        String.valueOf(err.httpStatus().value()),
                        err.reasonCode(),
                        msg
                ))
                .toList();

        return ResponseEntity.status(err.httpStatus())
                .body(new ErrorResponse(items));
    }
}
