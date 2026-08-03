package com.easyride.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VehicleImageDTO {

    private Long imageId;
    private String imageName;
    private String imageType;
    private String imagePath;
}