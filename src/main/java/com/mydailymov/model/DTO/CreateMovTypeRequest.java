package com.mydailymov.model.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateMovTypeRequest {

    @NotBlank
    private String name;

    @NotNull
    private Long classificationId;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Long getClassificationId() { return classificationId; }
    public void setClassificationId(Long classificationId) { this.classificationId = classificationId; }
}