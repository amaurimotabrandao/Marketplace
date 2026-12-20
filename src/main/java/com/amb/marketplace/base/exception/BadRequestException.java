package com.amb.marketplace.base.exception;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message)
    {
        super(message);
    }

    public BadRequestException(String recurso, Object valor) {
        super(recurso + ": " + valor);
    }
}
