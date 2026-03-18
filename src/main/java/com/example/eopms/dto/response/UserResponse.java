package com.example.eopms.dto.response;

import com.example.eopms.domain.enums.UserRole;

public record UserResponse(
        String email,
        String userName,
        UserRole role
) {
}
