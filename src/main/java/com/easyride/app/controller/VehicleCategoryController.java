package com.easyride.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import com.easyride.app.dto.VehicleCategoryDTO;
import com.easyride.app.entity.User;
import com.easyride.app.entity.Vehicle;
import com.easyride.app.entity.VehicleCategory;
import com.easyride.app.response.APIResponse;
import com.easyride.app.service.VehicleCategoryService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/category")
@CrossOrigin("*")
public class VehicleCategoryController {

	@Autowired
	private VehicleCategoryService vehicleCategoryService;

	@PostMapping
	public VehicleCategory saveCategory(@RequestBody VehicleCategory category) {
		
		
		return vehicleCategoryService.saveCategory(category);
	}

	@GetMapping
	public List<VehicleCategoryDTO> getAllCategories() {
		return vehicleCategoryService.getAllCategories();
	}

	@GetMapping("/{id}")
	public ResponseEntity<APIResponse> getVehicleCategoryById(@PathVariable Long id) {

		return vehicleCategoryService.getVehicleCategoryById(id)
				.map(existingcategory -> ResponseEntity.status(HttpStatus.FOUND)
						.body(new APIResponse("VehicleCategory Found", existingcategory)))
				.orElseGet(() -> new ResponseEntity<APIResponse>(new APIResponse("VehicleCategory Not Found", null),
						HttpStatus.NOT_FOUND));
	}

	@PutMapping("/{id}")
	public ResponseEntity<APIResponse> updateVehicle(@PathVariable Long id, @RequestBody Vehicle vehicle) {

		return ResponseEntity
				.ok(new APIResponse("VehicleCategory Found", vehicleCategoryService.updateVehicle(id, vehicle)));
	}

	@DeleteMapping("/{id}")
	public String deleteCategory(@PathVariable Long id) {
		vehicleCategoryService.deleteCategory(id);
		return "VehicleCategory Deleted Successfully";
	}
	
	@GetMapping("/token")
	public CsrfToken getToken(HttpServletRequest request)
	{
		return (CsrfToken) request.getAttribute("_csrf");
	}
}
