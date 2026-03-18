package com.example.eopms.exception;

public class BusinessException extends RuntimeException{

    public BusinessException(String exception) {
        super(exception);
    }
}
