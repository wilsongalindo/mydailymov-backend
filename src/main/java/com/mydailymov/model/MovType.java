package com.mydailymov.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "movtype")
public class MovType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "namemovtype", nullable = false, length = 255)
    private String namemovtype;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idmovclassification", nullable = false)
    private MovClassification classification;

    @Column(name = "creationdate", insertable = false, updatable = false)
    private LocalDateTime creationdate;

    @Column(name = "updatedate", insertable = false, updatable = false)
    private LocalDateTime updatedate;
}