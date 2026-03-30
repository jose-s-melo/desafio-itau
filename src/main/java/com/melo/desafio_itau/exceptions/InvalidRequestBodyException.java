package com.melo.desafio_itau.exceptions;

public class InvalidRequestBodyException extends RuntimeException {

    public InvalidRequestBodyException(String message) {
        super(message);
    }

    public InvalidRequestBodyException() {
        super();
    }
}
