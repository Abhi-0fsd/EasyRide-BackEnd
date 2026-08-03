package com.easyride.app.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long vehicleId;

    private String vehicleName;

    private String brand;

    private String model;

    @Column(unique = true)
    private String vehicleNumber;

    private Double rentPerDay;

    private String status;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private VehicleCategory category;

    @OneToMany(mappedBy = "vehicle")
    private List<Booking> bookings;

    @OneToMany(mappedBy = "vehicle",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY)
    
    private List<VehicleImage> images;

}