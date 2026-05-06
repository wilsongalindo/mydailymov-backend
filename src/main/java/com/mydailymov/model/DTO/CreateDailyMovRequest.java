package com.mydailymov.model.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class CreateDailyMovRequest {

    @NotNull
    @Positive
    private Double amount;

    @Size(max = 255)
    private String description;

    @NotNull
    private Long movTypeId;

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getDescription() { return description; }
    public void setDescription(String description) {
        this.description = (description != null) ? description.trim() : null;
    }

    public Long getMovTypeId() { return movTypeId; }
    public void setMovTypeId(Long movTypeId) { this.movTypeId = movTypeId; }
}