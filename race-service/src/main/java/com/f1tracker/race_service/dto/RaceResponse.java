package com.f1tracker.race_service.dto;

import com.f1tracker.race_service.model.RaceStatus;

import java.time.LocalDate;

public record RaceResponse(Long id, String name, String circuit,
                           LocalDate raceDate, RaceStatus status) {}
