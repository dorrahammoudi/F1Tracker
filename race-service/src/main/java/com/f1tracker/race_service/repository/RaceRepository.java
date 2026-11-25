package com.f1tracker.race_service.repository;

import com.f1tracker.race_service.model.Race;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RaceRepository extends JpaRepository<Race, Long> {
    List<Race> findAllByOrderByRaceDateAsc();
}
