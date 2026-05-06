package com.mydailymov.controller;

import com.mydailymov.model.DTO.CreateMovTypeRequest;
import com.mydailymov.model.DTO.MovTypeResponse;
import com.mydailymov.service.MovTypeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movtypes")
public class MovTypeController {

    private final MovTypeService service;

    public MovTypeController(MovTypeService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<MovTypeResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovTypeResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getMovTypeById(id));
    }

    @PostMapping
    public ResponseEntity<MovTypeResponse> create(@Valid @RequestBody CreateMovTypeRequest request) {
        return ResponseEntity.status(201).body(service.createMovType(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovTypeResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody CreateMovTypeRequest request) {

        return ResponseEntity.ok(service.updateMovType(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteMovType(id);
        return ResponseEntity.noContent().build();
    }
}