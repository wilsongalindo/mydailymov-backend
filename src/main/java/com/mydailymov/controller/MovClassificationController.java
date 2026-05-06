package com.mydailymov.controller;

import com.mydailymov.model.DTO.CreateMovClassificationRequest;
import com.mydailymov.model.DTO.MovClassificationResponse;
import com.mydailymov.service.MovClassificationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movclassifications")
public class MovClassificationController {

    private final MovClassificationService service;

    public MovClassificationController(MovClassificationService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<MovClassificationResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovClassificationResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<MovClassificationResponse> create(
            @Valid @RequestBody CreateMovClassificationRequest request) {

        return ResponseEntity.status(201).body(service.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovClassificationResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody CreateMovClassificationRequest request) {

        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}