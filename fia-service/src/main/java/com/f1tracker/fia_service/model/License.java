package com.f1tracker.fia_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "licenses")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class License {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "driver_number", nullable = false, unique = true)
    private Integer driverNumber;

    @Column(nullable = false, unique = true)
    private String licenseNumber;

    @Column(nullable = false)
    private String holderName;

    @Column(nullable = false)
    private LocalDate validUntil;

    @Column(nullable = false)
    private boolean suspended;
}