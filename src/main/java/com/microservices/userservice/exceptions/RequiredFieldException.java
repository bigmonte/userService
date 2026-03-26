package com.microservices.userservice.exceptions;

public class RequiredFieldException extends RuntimeException {

    private final String message;

    public RequiredFieldException(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
