package com.mydailymov.service;

import com.mydailymov.model.MovClassification;
import com.mydailymov.model.DTO.CreateMovClassificationRequest;
import com.mydailymov.model.DTO.MovClassificationResponse;
import com.mydailymov.repository.MovClassificationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MovClassificationService {

    private final MovClassificationRepository repository;

    public MovClassificationService(MovClassificationRepository repository) {
        this.repository = repository;
    }

    public List<MovClassificationResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(m -> new MovClassificationResponse(m.getId(), m.getName()))
                .toList();
    }

    public MovClassificationResponse getById(Long id) {
        MovClassification entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("CLASSIFICATION_NOT_FOUND"));

        return new MovClassificationResponse(entity.getId(), entity.getName());
    }

    public MovClassificationResponse create(CreateMovClassificationRequest request) {

        if (request == null || request.getName() == null || request.getName().isBlank()) {
            throw new RuntimeException("INVALID_CLASSIFICATION_DATA");
        }

        MovClassification entity = new MovClassification();
        entity.setName(request.getName().trim());
        LocalDateTime now = LocalDateTime.now();
        entity.setCreationDate(now);
        entity.setUpdateDate(now);

        MovClassification saved = repository.save(entity);

        return new MovClassificationResponse(saved.getId(), saved.getName());
    }

    public MovClassificationResponse update(Long id, CreateMovClassificationRequest request) {

        MovClassification entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("CLASSIFICATION_NOT_FOUND"));

        if (request.getName() != null) {
            entity.setName(request.getName().trim());
        }

        MovClassification updated = repository.save(entity);

        return new MovClassificationResponse(updated.getId(), updated.getName());
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("CLASSIFICATION_NOT_FOUND");
        }
        repository.deleteById(id);
    }
}