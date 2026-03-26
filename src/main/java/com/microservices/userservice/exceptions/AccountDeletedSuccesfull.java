package com.microservices.userservice.exceptions;

public class AccountDeletedSuccesfull extends RuntimeException {
    public final String message;

    public AccountDeletedSuccesfull(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
