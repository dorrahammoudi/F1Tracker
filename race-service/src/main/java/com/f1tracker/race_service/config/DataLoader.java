package com.f1tracker.race_service.config;

import com.f1tracker.race_service.model.Driver;
import com.f1tracker.race_service.model.Race;
import com.f1tracker.race_service.model.RaceStatus;
import com.f1tracker.race_service.model.Team;
import com.f1tracker.race_service.repository.DriverRepository;
import com.f1tracker.race_service.repository.RaceRepository;
import com.f1tracker.race_service.repository.TeamRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(TeamRepository teams, DriverRepository drivers, RaceRepository races) {
        return args -> {
            if (teams.count() > 0) return;

            Team rosso = teams.save(new Team(null, "Scuderia Rosso", "Italy"));
            Team silver = teams.save(new Team(null, "Silver Arrows", "Germany"));
            Team bull = teams.save(new Team(null, "Blue Bull Racing", "Austria"));

            drivers.save(new Driver(null, "Marco", "Bianchi", 16, "Italian", rosso));
            drivers.save(new Driver(null, "Luca", "Ferri", 55, "Italian", rosso));
            drivers.save(new Driver(null, "Hans", "Weber", 44, "German", silver));
            drivers.save(new Driver(null, "Tom", "Clarke", 63, "British", silver));
            drivers.save(new Driver(null, "Max", "Jansen", 1, "Dutch", bull));
            drivers.save(new Driver(null, "Diego", "Perez", 11, "Mexican", bull));

            races.save(new Race(null, "Monaco Grand Prix", "Circuit de Monaco", LocalDate.of(2027, 5, 23), RaceStatus.SCHEDULED));
            races.save(new Race(null, "Italian Grand Prix", "Monza", LocalDate.of(2027, 9, 5), RaceStatus.SCHEDULED));
            races.save(new Race(null, "British Grand Prix", "Silverstone", LocalDate.of(2027, 7, 11), RaceStatus.LIVE));
        };
    }
}