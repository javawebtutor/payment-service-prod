package com.payment.app.controller;

import com.payment.app.dto.PaymentRequest;
import com.payment.app.dto.PaymentResponse;
import com.payment.app.dto.PaymentResult;
import com.payment.app.headers.PaymentRequestHeaders;
import com.payment.app.service.PaymentService;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/payments")
    public ResponseEntity<PaymentResponse> createPayment(
            @RequestBody PaymentRequest request,
            @Parameter(hidden = true) PaymentRequestHeaders headers
    ) {
        // Controller remains thin. Headers validated via interceptor.
        PaymentResult result = paymentService.createPayment(request);

        return ResponseEntity.ok(new PaymentResponse(
                result.paymentId(),
                result.status().name()
        ));
    }
}
