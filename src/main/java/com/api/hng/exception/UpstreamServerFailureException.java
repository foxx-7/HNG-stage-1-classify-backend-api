package com.api.hng.exception;

public class UpstreamServerFailureException extends RuntimeException {
    public UpstreamServerFailureException(String message) {
        super(message);
    }
}
