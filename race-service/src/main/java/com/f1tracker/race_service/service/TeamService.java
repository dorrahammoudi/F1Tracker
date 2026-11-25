package com.f1tracker.race_service.service;

import com.f1tracker.race_service.dto.TeamRequest;
import com.f1tracker.race_service.dto.TeamResponse;
import com.f1tracker.race_service.exception.ConflictException;
import com.f1tracker.race_service.exception.NotFoundException;
import com.f1tracker.race_service.model.Team;
import com.f1tracker.race_service.repository.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamService {

    private final TeamRepository repository;

    public TeamService(TeamRepository repository) {
        this.repository = repository;
    }

    public List<TeamResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public TeamResponse findById(Long id) {
        return toResponse(getEntity(id));
    }

    public TeamResponse create(TeamRequest req) {
        if (repository.existsByName(req.name())) {
            throw new ConflictException("Team already exists: " + req.name());
        }
        Team team = new Team(null, req.name(), req.country());
        return toResponse(repository.save(team));
    }

    public TeamResponse update(Long id, TeamRequest req) {
        Team team = getEntity(id);
        team.setName(req.name());
        team.setCountry(req.country());
        return toResponse(repository.save(team));
    }

    public void delete(Long id) {
        repository.delete(getEntity(id));
    }

    public Team getEntity(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Team " + id + " not found"));
    }

    private TeamResponse toResponse(Team t) {
        return new TeamResponse(t.getId(), t.getName(), t.getCountry());
    }
}
