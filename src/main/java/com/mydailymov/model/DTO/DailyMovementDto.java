package com.mydailymov.model.DTO;

import java.time.LocalDateTime;

public class DailyMovementDto {

    private Long id;
    private LocalDateTime creationDate;
    private String description;
    private Double amount;
    private String movTypeName;

    public DailyMovementDto(Long id, LocalDateTime creationDate,
                            String description, Double amount,
                            String movTypeName) {
        this.id = id;
        this.creationDate = creationDate;
        this.description = description;
        this.amount = amount;
        this.movTypeName = movTypeName;
    }

    public Long getId() { return id; }
    public LocalDateTime getCreationDate() { return creationDate; }
    public String getDescription() { return description; }
    public Double getAmount() { return amount; }
    public String getMovTypeName() { return movTypeName; }
}