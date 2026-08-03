package com.easyride.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import com.easyride.app.entity.Booking;
import com.easyride.app.entity.Customer;
import com.easyride.app.entity.Invoice;
import com.easyride.app.entity.User;
import com.easyride.app.response.APIResponse;
import com.easyride.app.service.BookingService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/booking")
@CrossOrigin("*")
public class BookingController {

	@Autowired
	private BookingService bookingService;

	@PostMapping
	public Booking saveBooking(@RequestBody Booking booking) {
		return bookingService.saveBooking(booking);
	}

	@GetMapping
	public List<Booking> getAllBookings() {
		return bookingService.getAllBookings();
	}

	@GetMapping("/{id}")
	public ResponseEntity<APIResponse> getBookingById(@PathVariable Long id) {

		return (ResponseEntity<APIResponse>) bookingService.getBookingById(id)
				.map(existingbooking -> ResponseEntity.status(HttpStatus.FOUND)
						.body(new APIResponse("Booking Found", existingbooking)))
				.orElseGet(() -> new ResponseEntity<APIResponse>(new APIResponse("Booking Not Found", null),
						HttpStatus.NOT_FOUND));

	}

	@PutMapping("/{id}")
	public ResponseEntity<APIResponse> updateBooking(@PathVariable Long id, @RequestBody Booking booking) {

		return new ResponseEntity<>(new APIResponse("Booking Found", bookingService.updateBooking(id, booking)),
				HttpStatus.ACCEPTED);
	}

	@DeleteMapping("/{id}")
	public String deleteBooking(@PathVariable Long id) {
		bookingService.deleteBooking(id);
		return "Booking Deleted Successfully";
	}
	
	@GetMapping("/token")
	public CsrfToken getToken(HttpServletRequest request)
	{
		return (CsrfToken) request.getAttribute("_csrf");
	}
}
