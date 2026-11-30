package com.f1tracker.fia_service.service;

import com.f1tracker.fia_service.exception.DriverNotFoundException;
import com.f1tracker.fia_service.model.License;
import com.f1tracker.fia_service.repository.LicenseRepository;
import com.f1tracker.fia_service.repository.PenaltyRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FiaServiceTest {

    @Mock LicenseRepository licenseRepository;
    @Mock PenaltyRepository penaltyRepository;
    @InjectMocks FiaService service;

    private License license(LocalDate validUntil, boolean suspended) {
        return new License(1L, 16, "FIA-SL-TEST", "Test Driver", validUntil, suspended);
    }

    @Test
    void getLicense_throwsWhenDriverUnknown() {
        when(licenseRepository.findByDriverNumber(99)).thenReturn(Optional.empty());
        assertThrows(DriverNotFoundException.class, () -> service.getLicense(99));
    }

    @Test
    void isValid_trueWhenNotExpiredAndNotSuspended() {
        assertTrue(service.isValid(license(LocalDate.now().plusDays(30), false)));
    }

    @Test
    void isValid_falseWhenExpired() {
        assertFalse(service.isValid(license(LocalDate.now().minusDays(1), false)));
    }

    @Test
    void isValid_falseWhenSuspended() {
        assertFalse(service.isValid(license(LocalDate.now().plusDays(30), true)));
    }
}