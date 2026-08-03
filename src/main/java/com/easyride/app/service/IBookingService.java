package com.easyride.app.service;

import java.util.List;
import java.util.Optional;

import com.easyride.app.entity.Booking;

public interface IBookingService {

	Booking saveBooking(Booking booking);

	List<Booking> getAllBookings();

	Optional<Booking> getBookingById(Long id);

	void deleteBooking(Long id);
}
