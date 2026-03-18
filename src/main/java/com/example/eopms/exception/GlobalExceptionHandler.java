package com.example.eopms.exception;

import com.example.eopms.dto.response.ErrorResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
@RestControllerAdvice
public class GlobalExceptionHandler {

    private final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ResourceNotFountException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFOundException(ResourceNotFountException resourceNotFountException) {
        LocalDateTime localDateTime = LocalDateTime.now();
        logger.warn("{}  {}",
                resourceNotFountException.getMessage(),
                localDateTime);

        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                resourceNotFountException.getMessage(),
                localDateTime
        );

        return  ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(errorResponse);
}

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(BusinessException businessException) {
        LocalDateTime localDateTime = LocalDateTime.now();
        logger.warn("{} {}",
                businessException.getMessage(),
                localDateTime);

        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                businessException.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);
    }
}
