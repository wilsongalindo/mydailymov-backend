package com.mydailymov.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "dailymov")
public class DailyMov {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;

    private String description;

    // FK REAL en DB: idmovtype
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idmovtype", nullable = false)
    private MovType movtype;

    @Column(name = "creationdate", nullable = false, updatable = false, insertable = true)
    private LocalDateTime creationDate;

    @Column(name = "updatedate", nullable = false)
    private LocalDateTime updateDate;

    @Column(name = "creationuser", nullable = false)
    private Long creationuser;

    @Column(name = "updateuser")
    private Long updateuser;
}