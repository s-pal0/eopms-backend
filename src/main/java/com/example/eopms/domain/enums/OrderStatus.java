package com.example.eopms.domain.enums;

public enum OrderStatus {
    CREATED,
    PAID,
    PAYMENT_PENDING,
    CANCELLED,
    SHIPPED,
    DELIVERED;

    public boolean canBePaid() {
        return  this == PAYMENT_PENDING;
    }
    public boolean canBeCancelled() {
        return  this == PAYMENT_PENDING;
    }
    public boolean canBeShipped() {
        return  this == PAID;
    }
}
