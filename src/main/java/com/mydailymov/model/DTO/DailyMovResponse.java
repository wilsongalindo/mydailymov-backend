package com.mydailymov.model.DTO;

import java.time.LocalDateTime;

public class DailyMovResponse {

    private Long id;
    private Double amount;
    private String description;
    private LocalDateTime creationDate;
    private String movTypeName;

    public DailyMovResponse(Long id, Double amount, String description,
                            LocalDateTime creationDate, String movTypeName) {
        this.id = id;
        this.amount = amount;
        this.description = description;
        this.creationDate = creationDate;
        this.movTypeName = movTypeName;
    }

    public Long getId() { return id; }
    public Double getAmount() { return amount; }
    public String getDescription() { return description; }
    public LocalDateTime getCreationDate() { return creationDate; }
    public String getMovTypeName() { return movTypeName; }
}