package com.easyride.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import com.easyride.app.entity.Rental;
import com.easyride.app.entity.User;
import com.easyride.app.response.APIResponse;
import com.easyride.app.service.RentalService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/rental")
public class RentalController {

	@Autowired
	private RentalService rentalService;

	@PostMapping
	public Rental saveRental(@RequestBody Rental rental) {
		return rentalService.saveRental(rental);
	}

	@GetMapping
	public List<Rental> getAllRentals() {
		return rentalService.getAllRentals();
	}

	@GetMapping("/{id}")
	public ResponseEntity<APIResponse> getRentalById(@PathVariable Long id) {
		
		return rentalService.getRentalById(id).map(existingRental->
		 ResponseEntity.status(HttpStatus.FOUND).body(new APIResponse("Rental Found", existingRental))
	).orElseGet(()-> new ResponseEntity<APIResponse>(new APIResponse("Rental Not Found", null), HttpStatus.NOT_FOUND));
	
	}

	@PutMapping("/{id}")
	public ResponseEntity<APIResponse> updateRental(@PathVariable Long id, @RequestBody Rental rental) {

		return new ResponseEntity<>(new APIResponse("Rental Found", rentalService.updateRental(id, rental)),
				HttpStatus.ACCEPTED);
	}
	@DeleteMapping("/{id}")
	public String deleteRental(@PathVariable Long id) {
		rentalService.deleteRental(id);
		return "Rental Deleted Successfully";
	}
	
	@GetMapping("/token")
	public CsrfToken getToken(HttpServletRequest request)
	{
		return (CsrfToken) request.getAttribute("_csrf");
	}
}
