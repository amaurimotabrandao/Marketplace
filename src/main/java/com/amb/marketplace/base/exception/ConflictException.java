package com.amb.marketplace.base.exception;

public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);
    }

    public ConflictException(String recurso, Object valor) {
        super(recurso + ": " + valor);
    }
}
