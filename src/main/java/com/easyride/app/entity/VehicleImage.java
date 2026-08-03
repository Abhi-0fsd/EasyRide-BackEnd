package com.easyride.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehicleImage {

    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    private Long imageId;

    private String imageName;

    private String imageType;

    private String imagePath;

    @ManyToOne
    @JoinColumn(name="vehicle_id")
    @JsonIgnore
    private Vehicle vehicle;
}