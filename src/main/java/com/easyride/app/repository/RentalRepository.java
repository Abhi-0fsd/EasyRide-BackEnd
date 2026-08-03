package com.easyride.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.easyride.app.entity.Rental;

public interface RentalRepository extends JpaRepository<Rental, Long>{

}
