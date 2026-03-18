package com.example.eopms.domain.enums;

public enum UserRole {
    CUSTOMER,
    ADMIN;

    public boolean isAdmin() {
        return this == ADMIN;
    }
}
