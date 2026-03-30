package com.example.eopms.controller;

import com.example.eopms.dto.request.PaymentRequest;
import com.example.eopms.dto.response.PaymentResponse;
import com.example.eopms.security.CustomUserDetails;
import com.example.eopms.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<PaymentResponse> processPayment(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody PaymentRequest paymentRequest
    ) {
        return ResponseEntity.ok(paymentService.processPayment(userDetails, paymentRequest));
    }
}
