package com.example.eopms.dto.response;

import com.example.eopms.domain.enums.OrderStatus;

import java.math.BigDecimal;

public record OrderResponse(
        String userEmail,
        Long orderId,
        String orderNumber,
        BigDecimal amount,
        OrderStatus status
) {
}
