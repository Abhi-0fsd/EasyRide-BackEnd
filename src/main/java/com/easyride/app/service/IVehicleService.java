package com.easyride.app.service;

import java.io.IOException;
import java.lang.classfile.ClassFile.Option;
import java.util.List;
import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;

import com.easyride.app.dto.VehicleDTO;
import com.easyride.app.entity.Vehicle;

public interface IVehicleService {

	

	List<VehicleDTO> getAllVehicles();

	VehicleDTO getVehicleById(Long id);

	void deleteVehicle(Long id);
	
	VehicleDTO updateVehicle(Long id, VehicleDTO vehicleDto);
	VehicleDTO saveVehicle(VehicleDTO vehicleDto, MultipartFile[] images) throws IOException; 
}
