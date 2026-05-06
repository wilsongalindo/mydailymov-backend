package com.mydailymov.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "movclassification")
public class MovClassification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String name;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "creationdate", nullable = false, updatable = false, insertable = true)
    private LocalDateTime creationDate;

    @Column(name = "updatedate", nullable = false)
    private LocalDateTime updateDate;
}
