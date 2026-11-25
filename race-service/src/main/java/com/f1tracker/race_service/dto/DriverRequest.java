package com.f1tracker.race_service.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DriverRequest(
        @NotBlank(message = "firstName is required") String firstName,
        @NotBlank(message = "lastName is required") String lastName,
        @NotNull(message = "number is required") @Min(1) @Max(99) Integer number,
        @NotBlank(message = "nationality is required") String nationality,
        @NotNull(message = "teamId is required") Long teamId) {}
