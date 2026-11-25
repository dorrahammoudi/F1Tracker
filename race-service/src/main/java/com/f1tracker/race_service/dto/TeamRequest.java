package com.f1tracker.race_service.dto;

import jakarta.validation.constraints.NotBlank;

public record TeamRequest(
        @NotBlank(message = "name is required") String name,
        @NotBlank(message = "country is required") String country) {}
