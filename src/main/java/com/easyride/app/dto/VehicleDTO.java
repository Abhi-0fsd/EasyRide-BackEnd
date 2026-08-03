package com.easyride.app.dto;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VehicleDTO {

    private Long vehicleId;
    private String vehicleName;
    private String brand;
    private String model;
    private String vehicleNumber;
    private Double rentPerDay;
    private String status;
    private Long categoryId;
    private String categoryName;

    private List<VehicleImageDTO> images;

}