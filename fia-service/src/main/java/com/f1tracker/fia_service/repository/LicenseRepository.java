package com.f1tracker.fia_service.repository;

import com.f1tracker.fia_service.model.License;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LicenseRepository extends JpaRepository<License, Long> {
    Optional<License> findByDriverNumber(Integer driverNumber);
}