package com.souq99.notificationservice.domain.exception;

public class BadRequestException extends RuntimeException {

    public BadRequestException(String ex){
        super(ex);
    }
}
