package com.project.spring_boot.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "cars")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false)
    private String model;

    @Column(name = "manufacture_year")
    private int year;

    private String color;

    @Column(name = "registration_number", unique = true, nullable = false)
    private String registrationNumber;

    private double mileage;

    private double price;

    @Column(name = "is_electric")
    private boolean electric;

    @ManyToOne(optional = false)
    @JoinColumn(name = "owner_id", nullable = false)
    @JsonBackReference
    private User owner;

}
