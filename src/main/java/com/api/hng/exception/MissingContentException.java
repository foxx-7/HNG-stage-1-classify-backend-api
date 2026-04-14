package com.api.hng.exception;

public class MissingContentException extends RuntimeException {
    public MissingContentException(String message) {
        super(message);
    }
}
