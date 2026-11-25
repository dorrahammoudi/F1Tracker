package com.f1tracker.race_service.exception;

import java.time.Instant;

public record ErrorResponse(int status, String error, String message, Instant timestamp) {}
