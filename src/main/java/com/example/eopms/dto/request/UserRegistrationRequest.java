package com.example.eopms.dto.request;

import com.example.eopms.domain.enums.UserRole;
import jakarta.validation.constraints.NotBlank;

public record UserRegistrationRequest(
        @NotBlank String email,
        @NotBlank String password,
        @NotBlank String name,
        @NotBlank UserRole role
        ) {
}
