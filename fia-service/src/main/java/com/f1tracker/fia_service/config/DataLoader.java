package com.f1tracker.fia_service.config;

import com.f1tracker.fia_service.model.License;
import com.f1tracker.fia_service.model.Penalty;
import com.f1tracker.fia_service.repository.LicenseRepository;
import com.f1tracker.fia_service.repository.PenaltyRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadFiaData(LicenseRepository licenses, PenaltyRepository penalties) {
        return args -> {
            if (licenses.count() > 0) return;

            LocalDate ok = LocalDate.of(2027, 12, 31);
            licenses.save(new License(null, 16, "FIA-SL-2026-016", "Marco Bianchi", ok, false));
            licenses.save(new License(null, 55, "FIA-SL-2026-055", "Luca Ferri", ok, false));
            licenses.save(new License(null, 44, "FIA-SL-2026-044", "Hans Weber", ok, false));
            licenses.save(new License(null, 63, "FIA-SL-2025-063", "Tom Clarke", LocalDate.of(2026, 1, 31), false)); // expired
            licenses.save(new License(null, 1, "FIA-SL-2026-001", "Max Jansen", ok, false));
            licenses.save(new License(null, 11, "FIA-SL-2026-011", "Diego Perez", ok, true)); // suspended

            penalties.save(new Penalty(null, 16, "British Grand Prix", "TIME_PENALTY", 5, "Causing a collision"));
            penalties.save(new Penalty(null, 44, "Monaco Grand Prix", "TIME_PENALTY", 10, "Speeding in the pit lane"));
            penalties.save(new Penalty(null, 44, "Italian Grand Prix", "WARNING", 0, "Exceeding track limits"));
            penalties.save(new Penalty(null, 11, "British Grand Prix", "TIME_PENALTY", 5, "Unsafe release"));
        };
    }
}