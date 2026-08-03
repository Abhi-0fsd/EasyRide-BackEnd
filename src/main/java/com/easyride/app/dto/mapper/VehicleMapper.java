package com.easyride.app.dto.mapper;


import java.util.List;

import com.easyride.app.dto.VehicleDTO;
import com.easyride.app.dto.VehicleImageDTO;
import com.easyride.app.entity.Vehicle;
import com.easyride.app.entity.VehicleCategory;

public class VehicleMapper {

    // Entity -> DTO
	public static VehicleDTO toDTO(Vehicle vehicle) {

	    VehicleDTO dto = new VehicleDTO();

	    dto.setVehicleId(vehicle.getVehicleId());
	    dto.setVehicleName(vehicle.getVehicleName());
	    dto.setBrand(vehicle.getBrand());
	    dto.setModel(vehicle.getModel());
	    dto.setVehicleNumber(vehicle.getVehicleNumber());
	    dto.setRentPerDay(vehicle.getRentPerDay());
	    dto.setStatus(vehicle.getStatus());

	    if(vehicle.getCategory()!=null){
	        dto.setCategoryId(vehicle.getCategory().getCategoryId());
	        dto.setCategoryName(vehicle.getCategory().getCategoryName());
	    }

	    if(vehicle.getImages()!=null){

	    	
	    	List<VehicleImageDTO> imageDto = vehicle.getImages().stream().map(img->{
	    		return new VehicleImageDTO(img.getImageId(), img.getImageName(), img.getImageType(), "http://localhost:8080/uploads/"+img.getImagePath());
	    	}).toList();
	    	
	    	
	    	
	       dto.setImages(imageDto);

	    }

	    return dto;
	}

    // DTO -> Entity
    public static Vehicle toEntity(VehicleDTO dto, VehicleCategory category) {
        if (dto == null) {
            return null;
        }

        Vehicle vehicle = new Vehicle();

        vehicle.setVehicleId(dto.getVehicleId());
        vehicle.setVehicleName(dto.getVehicleName());
        vehicle.setBrand(dto.getBrand());
        vehicle.setModel(dto.getModel());
        vehicle.setVehicleNumber(dto.getVehicleNumber());
        vehicle.setRentPerDay(dto.getRentPerDay());
        vehicle.setStatus(dto.getStatus());

        vehicle.setCategory(category);

        return vehicle;
    }
}