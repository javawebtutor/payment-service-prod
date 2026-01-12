package com.payment.app.interceptor;

import com.payment.app.error.exception.HeaderValidationException;
import com.payment.app.headers.PaymentHeaders;
import com.payment.app.resolver.PaymentRequestHeadersArgumentResolver;
import com.payment.app.validation.PaymentHeaderValidator;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.MapBindingResult;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class HeaderInterceptor implements HandlerInterceptor {

    private final PaymentHeaderValidator paymentHeaderValidator;

    public HeaderInterceptor(PaymentHeaderValidator paymentHeaderValidator) {
        this.paymentHeaderValidator = paymentHeaderValidator;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {

        Map<String, String> headers = new LinkedHashMap<>();
        headers.put(PaymentHeaders.X_REQUEST_ID, request.getHeader(PaymentHeaders.X_REQUEST_ID));
        headers.put(PaymentHeaders.X_CLIENT_ID, request.getHeader(PaymentHeaders.X_CLIENT_ID));
        headers.put(PaymentHeaders.X_SESSION_ID, request.getHeader(PaymentHeaders.X_SESSION_ID));
        headers.put(PaymentHeaders.X_CORRELATION_ID, request.getHeader(PaymentHeaders.X_CORRELATION_ID));

        // ✅ FIX: Use MapBindingResult for Map targets
        Errors errors = new MapBindingResult(headers, "paymentHeaders");
        paymentHeaderValidator.validate(headers, errors);

        if (errors.hasErrors()) {
            List<String> messages = errors.getAllErrors().stream()
                    .map(e -> e.getDefaultMessage() == null ? "Invalid header" : e.getDefaultMessage())
                    .toList();
            throw new HeaderValidationException(messages);
        }

        PaymentRequestHeadersArgumentResolver.setAttributes(
                request,
                headers.get(PaymentHeaders.X_REQUEST_ID),
                headers.get(PaymentHeaders.X_CLIENT_ID),
                headers.get(PaymentHeaders.X_SESSION_ID),
                headers.get(PaymentHeaders.X_CORRELATION_ID)
        );

        MDC.put("requestId", headers.get(PaymentHeaders.X_REQUEST_ID));
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        MDC.remove("requestId");
    }
}
