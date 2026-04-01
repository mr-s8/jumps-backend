package com.example.jumps.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "jumps")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Jump {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "jump_number", nullable = false, unique = true)
    private int jumpNumber;

    @Column(name = "exit_altitude", nullable = false)
    private int exitAltitude;

    @Column(name = "freefall_time", nullable = false)
    private int freefallTime;

    @Column(nullable = false)
    private String location;

    private String aircraft;

    @Column(name = "jump_date", nullable = false)
    private LocalDate jumpDate;

    @Column(columnDefinition = "TEXT")
    private String notes;
}