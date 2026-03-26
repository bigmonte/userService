package com.microservices.userservice.exceptions;

    public class InvalidEmailException extends RuntimeException {
        public final String message;


        public InvalidEmailException(String message) {
            this.message = message;
        }

        @Override
        public String getMessage() {
            return message;
        }
    }
