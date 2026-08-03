package com.easyride.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.easyride.app.entity.VehicleCategory;

public interface VehicleCategoryRepository extends JpaRepository<VehicleCategory, Long> {

}
