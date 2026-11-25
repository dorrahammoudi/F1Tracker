package com.f1tracker.race_service.service;

import com.f1tracker.race_service.dto.DriverRequest;
import com.f1tracker.race_service.dto.DriverResponse;
import com.f1tracker.race_service.exception.ConflictException;
import com.f1tracker.race_service.model.Driver;
import com.f1tracker.race_service.model.Team;
import com.f1tracker.race_service.repository.DriverRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DriverServiceTest {

    @Mock DriverRepository driverRepository;
    @Mock TeamService teamService;
    @InjectMocks DriverService driverService;

    private final DriverRequest request =
            new DriverRequest("Marco", "Bianchi", 16, "Italian", 1L);

    @Test
    void create_shouldSaveDriver_whenNumberIsFree() {
        Team team = new Team(1L, "Scuderia Rosso", "Italy");
        when(driverRepository.existsByNumber(16)).thenReturn(false);
        when(teamService.getEntity(1L)).thenReturn(team);
        when(driverRepository.save(any(Driver.class))).thenAnswer(inv -> {
            Driver d = inv.getArgument(0);
            d.setId(10L);
            return d;
        });

        DriverResponse response = driverService.create(request);

        assertEquals(10L, response.id());
        assertEquals("Scuderia Rosso", response.teamName());
        verify(driverRepository).save(any(Driver.class));
    }

    @Test
    void create_shouldThrowConflict_whenNumberAlreadyUsed() {
        when(driverRepository.existsByNumber(16)).thenReturn(true);

        assertThrows(ConflictException.class, () -> driverService.create(request));

        verify(driverRepository, never()).save(any());
    }
}
