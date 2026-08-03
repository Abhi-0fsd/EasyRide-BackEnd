package com.easyride.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.easyride.app.entity.Rental;
import com.easyride.app.repository.RentalRepository;

@Service
public class RentalService implements IRentalService {

	@Autowired
	private RentalRepository rentalRepository;

	@Override
	public Rental saveRental(Rental rental) {
		return rentalRepository.save(rental);
	}

	@Override
	public List<Rental> getAllRentals() {
		return rentalRepository.findAll();
	}

	@Override
	public Optional<Rental> getRentalById(Long id) {
		return rentalRepository.findById(id);
	}

	@Override
	public void deleteRental(Long id) {
		rentalRepository.deleteById(id);
	}

	public Object updateRental(Long id, Rental rental) {
		// TODO Auto-generated method stub
		return null;
	}
}
