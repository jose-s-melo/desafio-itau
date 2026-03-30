package com.melo.desafio_itau.exceptions;

public class AfterNowException extends RuntimeException {

    public AfterNowException(String message) {
        super(message);
    }

    public AfterNowException() {
        super();
    }
}
