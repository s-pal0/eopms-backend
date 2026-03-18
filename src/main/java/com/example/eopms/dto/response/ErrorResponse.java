package com.example.eopms.dto.response;

import java.time.LocalDateTime;

public record ErrorResponse(
        int errorStatusCode,
        String errorMessage,
        LocalDateTime localDateTime
) {
}
