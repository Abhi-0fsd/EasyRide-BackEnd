package com.easyride.app.dto.mapper;

import com.easyride.app.dto.VehicleCategoryDTO;
import com.easyride.app.entity.VehicleCategory;

public class CategoryMapper {

	// Convert Entity to DTO
	public static VehicleCategoryDTO toDTO(VehicleCategory category) {
		if (category == null) {
			return null;
		}

		VehicleCategoryDTO dto = new VehicleCategoryDTO();
		dto.setCategoryId(category.getCategoryId());
		dto.setCategoryName(category.getCategoryName());
		dto.setDescription(category.getDescription());

		return dto;
	}

	// Convert DTO to Entity
	public static VehicleCategory toEntity(VehicleCategoryDTO dto) {
		if (dto == null) {
			return null;
		}

		VehicleCategory category = new VehicleCategory();
		category.setCategoryId(dto.getCategoryId());
		category.setCategoryName(dto.getCategoryName());
		category.setDescription(dto.getDescription());

		return category;
	}
}