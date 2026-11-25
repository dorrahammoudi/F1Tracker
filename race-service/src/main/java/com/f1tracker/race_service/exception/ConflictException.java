package com.f1tracker.race_service.exception;

public class ConflictException extends RuntimeException {
    public ConflictException(String message) { super(message); }
}
