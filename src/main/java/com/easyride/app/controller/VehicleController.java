package com.easyride.app.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.easyride.app.dto.VehicleDTO;
import com.easyride.app.dto.mapper.VehicleMapper;
import com.easyride.app.entity.Vehicle;
import com.easyride.app.response.APIResponse;
import com.easyride.app.service.VehicleService;

import jakarta.servlet.http.HttpServletRequest;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("api/vehicle")
@CrossOrigin("*")
public class VehicleController {

	@Autowired
	private VehicleService vehicleService;

	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public VehicleDTO saveVehicle(@RequestParam("vehicle") String vehicleData,
			@RequestParam(value = "images", required = false) MultipartFile[] images) throws IOException {

		ObjectMapper objectMapper = new ObjectMapper();
		
		VehicleDTO vehicleDto = objectMapper.readValue(vehicleData, VehicleDTO.class);
		
		System.out.println(vehicleData);
		
		
		return vehicleService.saveVehicle(vehicleDto, images);
	}

	@GetMapping
	public List<VehicleDTO> getAllVehicles() {
		return vehicleService.getAllVehicles();
	}

	@GetMapping("/{id}")
	public ResponseEntity<APIResponse> getVehicleById(@PathVariable Long id) {

		return ResponseEntity.status(HttpStatus.OK)
				.body(new APIResponse("Vehicle Found", vehicleService.getVehicleById(id)));
	}

	@PutMapping("/{id}")
	public ResponseEntity<APIResponse> updateVehicle(@PathVariable Long id, @RequestBody VehicleDTO vehicleDto) {

		return ResponseEntity.ok(new APIResponse("Vehicle Found", vehicleService.updateVehicle(id, vehicleDto)));
	}

	@DeleteMapping("/{id}")
	public String deleteVehicle(@PathVariable Long id) {
		vehicleService.deleteVehicle(id);
		return "Vehicle Deleted Successfully";
	}

}