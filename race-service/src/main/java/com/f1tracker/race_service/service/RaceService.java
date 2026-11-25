package com.f1tracker.race_service.service;

import com.f1tracker.race_service.dto.RaceRequest;
import com.f1tracker.race_service.dto.RaceResponse;
import com.f1tracker.race_service.exception.ConflictException;
import com.f1tracker.race_service.exception.NotFoundException;
import com.f1tracker.race_service.model.Race;
import com.f1tracker.race_service.model.RaceStatus;
import com.f1tracker.race_service.repository.RaceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RaceService {

    private final RaceRepository repository;

    public RaceService(RaceRepository repository) {
        this.repository = repository;
    }

    public List<RaceResponse> findAll() {
        return repository.findAllByOrderByRaceDateAsc().stream().map(this::toResponse).toList();
    }

    public RaceResponse findById(Long id) {
        return toResponse(getEntity(id));
    }

    public RaceResponse create(RaceRequest req) {
        Race race = new Race(null, req.name(), req.circuit(), req.raceDate(), RaceStatus.SCHEDULED);
        return toResponse(repository.save(race));
    }

    public RaceResponse updateStatus(Long id, RaceStatus newStatus) {
        Race race = getEntity(id);
        if (race.getStatus() == RaceStatus.FINISHED) {
            throw new ConflictException("Race " + id + " is already finished");
        }
        race.setStatus(newStatus);
        return toResponse(repository.save(race));
    }

    public void delete(Long id) {
        repository.delete(getEntity(id));
    }

    public Race getEntity(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Race " + id + " not found"));
    }

    private RaceResponse toResponse(Race r) {
        return new RaceResponse(r.getId(), r.getName(), r.getCircuit(), r.getRaceDate(), r.getStatus());
    }
}
