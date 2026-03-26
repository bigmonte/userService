package com.microservices.userservice.exceptions;

public class EmailAlreadyExistException extends RuntimeException {
    public final String message;

    public EmailAlreadyExistException(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
