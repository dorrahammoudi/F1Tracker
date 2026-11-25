package com.f1tracker.race_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record RaceRequest(
        @NotBlank(message = "name is required") String name,
        @NotBlank(message = "circuit is required") String circuit,
        @NotNull(message = "raceDate is required") LocalDate raceDate) {}
