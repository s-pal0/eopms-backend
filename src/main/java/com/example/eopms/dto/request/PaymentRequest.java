package com.example.eopms.dto.request;

import jakarta.validation.constraints.NotNull;

public record PaymentRequest(
        @NotNull Long orderId,
        @NotNull String transactionId
) {
}
