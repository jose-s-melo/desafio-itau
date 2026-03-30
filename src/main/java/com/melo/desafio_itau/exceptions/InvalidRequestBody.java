package com.melo.desafio_itau.exceptions;

public class InvalidRequestBody extends RuntimeException {

    public InvalidRequestBody(String message) {
        super(message);
    }

    public InvalidRequestBody() {
        super();
    }
}
