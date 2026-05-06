package com.mydailymov.service;

import com.mydailymov.model.DTO.CreateMovTypeRequest;
import com.mydailymov.model.DTO.MovTypeResponse;
import com.mydailymov.model.MovClassification;
import com.mydailymov.model.MovType;
import com.mydailymov.repository.MovClassificationRepository;
import com.mydailymov.repository.MovTypeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MovTypeService {

    private final MovTypeRepository repository;
    private final MovClassificationRepository classificationRepository;

    public MovTypeService(MovTypeRepository repository,
                          MovClassificationRepository classificationRepository) {
        this.repository = repository;
        this.classificationRepository = classificationRepository;
    }

    public List<MovTypeResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(m -> new MovTypeResponse(
                        m.getId(),
                        m.getNamemovtype()
                ))
                .toList();
    }

    public MovTypeResponse getMovTypeById(Long id) {
        MovType movType = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("MOVTYPE_NOT_FOUND"));

        return new MovTypeResponse(movType.getId(), movType.getNamemovtype());
    }

    public MovTypeResponse createMovType(CreateMovTypeRequest request) {

        if (request == null ||
                request.getName() == null || request.getName().isBlank() ||
                request.getClassificationId() == null) {

            throw new RuntimeException("INVALID_MOVTYPE_DATA");
        }

        MovClassification classification = classificationRepository
                .findById(request.getClassificationId())
                .orElseThrow(() -> new RuntimeException("CLASSIFICATION_NOT_FOUND"));

        MovType movType = new MovType();
        movType.setNamemovtype(request.getName().trim());
        movType.setClassification(classification);
        LocalDateTime now = LocalDateTime.now();
        movType.setCreationdate(now);
        movType.setUpdatedate(now);

        MovType saved = repository.save(movType);

        return new MovTypeResponse(saved.getId(), saved.getNamemovtype());
    }

    public void deleteMovType(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("MOVTYPE_NOT_FOUND");
        }
        repository.deleteById(id);
    }

    public MovTypeResponse updateMovType(Long id, CreateMovTypeRequest request) {

        MovType movType = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("MOVTYPE_NOT_FOUND"));

        if (request.getName() != null) {
            movType.setNamemovtype(request.getName().trim());
        }

        if (request.getClassificationId() != null) {

            MovClassification classification = classificationRepository
                    .findById(request.getClassificationId())
                    .orElseThrow(() -> new RuntimeException("CLASSIFICATION_NOT_FOUND"));

            movType.setClassification(classification);
        }

        MovType updated = repository.save(movType);

        return new MovTypeResponse(updated.getId(), updated.getNamemovtype());
    }
}