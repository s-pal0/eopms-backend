package com.example.eopms.dto.request;

import com.example.eopms.domain.enums.UserRole;
import jakarta.validation.constraints.NotBlank;

public record AuthRequest(
        @NotBlank String email,
        @NotBlank String password,
        @NotBlank UserRole role
) {
}
