package com.mydailymov.service;

import com.mydailymov.model.DTO.CreateDailyMovRequest;
import com.mydailymov.model.DTO.DailyMovResponse;
import com.mydailymov.model.DTO.DailyMovementDto;
import com.mydailymov.model.DailyMov;
import com.mydailymov.model.MovType;
import com.mydailymov.repository.DailyMovRepository;
import com.mydailymov.repository.MovTypeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class DailyMovService {

    private final DailyMovRepository repository;
    private final MovTypeRepository movTypeRepository;

    public DailyMovService(DailyMovRepository repository,
                           MovTypeRepository movTypeRepository) {
        this.repository = repository;
        this.movTypeRepository = movTypeRepository;
    }

    // CREATE
    public DailyMovResponse create(CreateDailyMovRequest request) {

        MovType movType = movTypeRepository.findById(request.getMovTypeId())
                .orElseThrow(() -> new RuntimeException("MOVTYPE_NOT_FOUND"));

        DailyMov entity = new DailyMov();
        entity.setAmount(request.getAmount());
        entity.setDescription(request.getDescription());
        entity.setMovtype(movType);

        LocalDateTime now = LocalDateTime.now();
        entity.setCreationDate(now);
        entity.setUpdateDate(now);

        Long userId = getCurrentUserId();
        entity.setCreationuser(userId);
        entity.setUpdateuser(userId);

        DailyMov saved = repository.save(entity);

        return toResponse(saved);
    }

    // GET
    public DailyMovResponse getById(Long id) {
        DailyMov entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("DAILYMOV_NOT_FOUND"));

        return toResponse(entity);
    }

    // UPDATE
    public DailyMovResponse update(Long id, CreateDailyMovRequest request) {

        DailyMov entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("DAILYMOV_NOT_FOUND"));

        if (request.getAmount() != null) {
            entity.setAmount(request.getAmount());
        }

        if (request.getDescription() != null) {
            entity.setDescription(request.getDescription());
        }

        if (request.getMovTypeId() != null) {
            MovType movType = movTypeRepository.findById(request.getMovTypeId())
                    .orElseThrow(() -> new RuntimeException("MOVTYPE_NOT_FOUND"));

            entity.setMovtype(movType);
        }

        entity.setUpdateDate(LocalDateTime.now());
        entity.setUpdateuser(getCurrentUserId());

        DailyMov updated = repository.save(entity);

        return toResponse(updated);
    }

    // DELETE
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("DAILYMOV_NOT_FOUND");
        }
        repository.deleteById(id);
    }

    // PAGINACIÓN
    public Page<DailyMovementDto> getMovements(Pageable pageable) {
        return repository.findAll(pageable)
                .map(this::convertToDto);
    }

    // MOCK USER (luego JWT)
    private Long getCurrentUserId() {
        return 13L;
    }

    // MAPPERS
    private DailyMovResponse toResponse(DailyMov entity) {
        return new DailyMovResponse(
                entity.getId(),
                entity.getAmount(),
                entity.getDescription(),
                entity.getCreationDate(),
                entity.getMovtype().getNamemovtype()
        );
    }

    private DailyMovementDto convertToDto(DailyMov movement) {
        return new DailyMovementDto(
                movement.getId(),
                movement.getCreationDate(),
                movement.getDescription(),
                movement.getAmount(),
                movement.getMovtype().getNamemovtype()
        );
    }
}