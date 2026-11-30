package com.f1tracker.fia_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "penalties")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Penalty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "driver_number", nullable = false)
    private Integer driverNumber;

    @Column(nullable = false)
    private String raceName;

    @Column(name = "penalty_type", nullable = false)
    private String type;

    @Column(name = "penalty_seconds", nullable = false)
    private Integer seconds;

    @Column(nullable = false)
    private String reason;
}