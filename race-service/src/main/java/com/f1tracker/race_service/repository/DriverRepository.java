package com.f1tracker.race_service.repository;

import com.f1tracker.race_service.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DriverRepository extends JpaRepository<Driver, Long> {
    boolean existsByNumber(Integer number);
}
