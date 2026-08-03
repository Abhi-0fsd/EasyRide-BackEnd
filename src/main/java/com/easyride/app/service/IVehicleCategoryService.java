package com.easyride.app.service;

import java.util.List;
import java.util.Optional;

import com.easyride.app.dto.VehicleCategoryDTO;
import com.easyride.app.entity.VehicleCategory;

public interface IVehicleCategoryService {

	VehicleCategory saveCategory(VehicleCategory category);

	List<VehicleCategoryDTO> getAllCategories();

	Optional<VehicleCategory> getVehicleCategoryById(Long id);

	void deleteCategory(Long id);

}
