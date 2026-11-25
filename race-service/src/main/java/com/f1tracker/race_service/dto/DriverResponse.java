package com.f1tracker.race_service.dto;

public record DriverResponse(Long id, String firstName, String lastName,
                             Integer number, String nationality,
                             Long teamId, String teamName) {}
