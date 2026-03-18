package com.example.eopms.dto.response;

import com.example.eopms.domain.enums.PaymentStatus;

public record PaymentResponse(
        Long paymentId,
        Long orderId,
        PaymentStatus paymentStatus
) {
}
