package com.f1tracker.race_service.dto;

import com.f1tracker.race_service.model.RaceStatus;
import jakarta.validation.constraints.NotNull;

public record RaceStatusRequest(@NotNull(message = "status is required") RaceStatus status) {}
