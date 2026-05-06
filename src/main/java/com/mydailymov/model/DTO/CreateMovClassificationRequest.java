package com.mydailymov.model.DTO;

import jakarta.validation.constraints.NotBlank;

public class CreateMovClassificationRequest {

    @NotBlank
    private String name;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}