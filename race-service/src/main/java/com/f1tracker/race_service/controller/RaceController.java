package com.f1tracker.race_service.controller;

import com.f1tracker.race_service.dto.RaceRequest;
import com.f1tracker.race_service.dto.RaceResponse;
import com.f1tracker.race_service.dto.RaceStatusRequest;
import com.f1tracker.race_service.service.RaceService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Races", description = "Season calendar and race status")
@RestController
@RequestMapping("/api/v1/races")
public class RaceController {

    private final RaceService service;

    public RaceController(RaceService service) {
        this.service = service;
    }

    @GetMapping
    public List<RaceResponse> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public RaceResponse getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RaceResponse create(@Valid @RequestBody RaceRequest request) {
        return service.create(request);
    }

    @PatchMapping("/{id}/status")
    public RaceResponse updateStatus(@PathVariable Long id,
                                     @Valid @RequestBody RaceStatusRequest request) {
        return service.updateStatus(id, request.status());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
