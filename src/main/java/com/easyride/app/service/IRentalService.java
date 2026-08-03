package com.easyride.app.service;

import java.util.List;
import java.util.Optional;

import com.easyride.app.entity.Rental;

public interface IRentalService {

	Rental saveRental(Rental rental);

	List<Rental> getAllRentals();

	Optional<Rental> getRentalById(Long id);

	void deleteRental(Long id);
}
