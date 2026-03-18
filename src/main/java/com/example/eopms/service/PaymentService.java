package com.example.eopms.service;

import com.example.eopms.dto.request.PaymentRequest;
import com.example.eopms.dto.response.PaymentResponse;
import com.example.eopms.security.CustomUserDetails;

public interface PaymentService {

    PaymentResponse processPayment(CustomUserDetails userDetails, PaymentRequest paymentRequest);
}
