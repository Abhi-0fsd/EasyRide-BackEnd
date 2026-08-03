package com.easyride.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.easyride.app.entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

}
