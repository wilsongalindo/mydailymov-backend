package com.mydailymov.model.DTO;

public class MovTypeResponse {

    private Long id;
    private String name;

    public MovTypeResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
}