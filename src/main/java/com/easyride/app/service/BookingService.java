package com.easyride.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.easyride.app.entity.Booking;
import com.easyride.app.entity.Payment;
import com.easyride.app.repository.BookingRepository;

@Service
public class BookingService implements IBookingService {

	@Autowired
	private BookingRepository bookingRepository;

	@Override
	public Booking saveBooking(Booking booking) {
		return bookingRepository.save(booking);
	}

	@Override
	public List<Booking> getAllBookings() {
		return bookingRepository.findAll();
	}

	@Override
	public Optional<Booking> getBookingById(Long id) {
		return bookingRepository.findById(id);
	}

	@Override
	public void deleteBooking(Long id) {
		bookingRepository.deleteById(id);
	}

	public Object updatePayment(Long id, Payment payment) {
		// TODO Auto-generated method stub
		return null;
	}

	public Object updateBooking(Long id, Booking booking) {
		// TODO Auto-generated method stub
		return null;
	}

}
