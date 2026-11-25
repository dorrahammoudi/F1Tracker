package com.f1tracker.race_service.service;

import com.f1tracker.race_service.dto.DriverRequest;
import com.f1tracker.race_service.dto.DriverResponse;
import com.f1tracker.race_service.exception.ConflictException;
import com.f1tracker.race_service.exception.NotFoundException;
import com.f1tracker.race_service.model.Driver;
import com.f1tracker.race_service.model.Team;
import com.f1tracker.race_service.repository.DriverRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverService {

    private final DriverRepository repository;
    private final TeamService teamService;

    public DriverService(DriverRepository repository, TeamService teamService) {
        this.repository = repository;
        this.teamService = teamService;
    }

    public List<DriverResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public DriverResponse findById(Long id) {
        return toResponse(getEntity(id));
    }

    public DriverResponse create(DriverRequest req) {
        if (repository.existsByNumber(req.number())) {
            throw new ConflictException("Driver number already used: " + req.number());
        }
        Team team = teamService.getEntity(req.teamId());
        Driver driver = new Driver(null, req.firstName(), req.lastName(),
                req.number(), req.nationality(), team);
        return toResponse(repository.save(driver));
    }

    public void delete(Long id) {
        repository.delete(getEntity(id));
    }

    private Driver getEntity(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Driver " + id + " not found"));
    }

    private DriverResponse toResponse(Driver d) {
        return new DriverResponse(d.getId(), d.getFirstName(), d.getLastName(),
                d.getNumber(), d.getNationality(),
                d.getTeam().getId(), d.getTeam().getName());
    }
}
