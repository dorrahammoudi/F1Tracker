package com.f1tracker.fia_service.repository;

import com.f1tracker.fia_service.model.Penalty;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PenaltyRepository extends JpaRepository<Penalty, Long> {
    List<Penalty> findByDriverNumber(Integer driverNumber);
}