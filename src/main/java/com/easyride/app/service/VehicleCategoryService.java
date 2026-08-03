package com.easyride.app.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.easyride.app.dto.VehicleCategoryDTO;
import com.easyride.app.dto.mapper.CategoryMapper;
import com.easyride.app.entity.Vehicle;
import com.easyride.app.entity.VehicleCategory;
import com.easyride.app.exception.ResourceNotFoundException;
import com.easyride.app.repository.VehicleCategoryRepository;

@Service
public class VehicleCategoryService implements IVehicleCategoryService {

	@Autowired
	private VehicleCategoryRepository vehicleCategoryRepository;

	@Override
	public VehicleCategory saveCategory(VehicleCategory category) {
		return vehicleCategoryRepository.save(category);
	}

	@Override
	public List<VehicleCategoryDTO> getAllCategories() {

	    return vehicleCategoryRepository.findAll()
	            .stream()
	            .map(category -> CategoryMapper.toDTO(category))
	            .toList();
	}

	
	@Override
	public Optional<VehicleCategory> getVehicleCategoryById(Long id) {
	    return vehicleCategoryRepository.findById(id);
	}

	@Override
	public void deleteCategory(Long id) {
		
		vehicleCategoryRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Category not found for this id:"+id));
		
		vehicleCategoryRepository.deleteById(id);
	}

	public Object updateVehicle(Long id, Vehicle vehicle) {
		// TODO Auto-generated method stub
		return null;
	}
}
