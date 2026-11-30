package com.f1tracker.fia_service.service;

import com.f1tracker.fia_service.exception.DriverNotFoundException;
import com.f1tracker.fia_service.model.License;
import com.f1tracker.fia_service.model.Penalty;
import com.f1tracker.fia_service.repository.LicenseRepository;
import com.f1tracker.fia_service.repository.PenaltyRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FiaService {

    private final LicenseRepository licenseRepository;
    private final PenaltyRepository penaltyRepository;

    public FiaService(LicenseRepository licenseRepository, PenaltyRepository penaltyRepository) {
        this.licenseRepository = licenseRepository;
        this.penaltyRepository = penaltyRepository;
    }

    public License getLicense(int driverNumber) {
        return licenseRepository.findByDriverNumber(driverNumber)
                .orElseThrow(() -> new DriverNotFoundException(driverNumber));
    }

    /** A license is valid if it is not suspended and not expired. */
    public boolean isValid(License license) {
        return !license.isSuspended() && !license.getValidUntil().isBefore(LocalDate.now());
    }

    public List<Penalty> getPenalties(int driverNumber) {
        getLicense(driverNumber); // throws the SOAP Fault if the driver is unknown
        return penaltyRepository.findByDriverNumber(driverNumber);
    }
}