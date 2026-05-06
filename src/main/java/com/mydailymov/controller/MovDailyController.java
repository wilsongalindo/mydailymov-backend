package com.mydailymov.controller;

import com.mydailymov.model.DTO.CreateDailyMovRequest;
import com.mydailymov.model.DTO.DailyMovResponse;
import com.mydailymov.model.DTO.DailyMovementDto;
import com.mydailymov.service.DailyMovService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dailymov")
public class MovDailyController {

    private final DailyMovService service;

    public MovDailyController(DailyMovService service) {
        this.service = service;
    }

    // 🔹 CREATE
    @PostMapping
    public ResponseEntity<DailyMovResponse> create(
            @Valid @RequestBody CreateDailyMovRequest request) {

        return ResponseEntity.status(201).body(service.create(request));
    }

    // 🔹 GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<DailyMovResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // 🔹 UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<DailyMovResponse> update(
            @PathVariable Long id,
            @RequestBody CreateDailyMovRequest request) {

        return ResponseEntity.ok(service.update(id, request));
    }

    // 🔹 DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // 🔹 GET ALL (PAGINADO)
    @GetMapping
    public ResponseEntity<Page<DailyMovementDto>> getAll(Pageable pageable) {
        return ResponseEntity.ok(service.getMovements(pageable));
    }
}