package com.easyride.app.dto.mapper;

import com.easyride.app.dto.BookingDTO;
import com.easyride.app.entity.Booking;
import com.easyride.app.entity.Customer;
import com.easyride.app.entity.Vehicle;
import com.easyride.app.entity.Payment;

public class BookingMapper {

	// Entity -> DTO
	public static BookingDTO toDTO(Booking booking) {
		if (booking == null) {
			return null;
		}

		BookingDTO dto = new BookingDTO();
		dto.setBookingId(booking.getBookingId());
		dto.setStartDate(booking.getStartDate());
		dto.setEndDate(booking.getEndDate());
		dto.setTotalAmount(booking.getTotalAmount());
		dto.setBookingStatus(booking.getBookingStatus());

		if (booking.getCustomer() != null) {
			dto.setCustomerId(booking.getCustomer().getCustomerId());
		}

		if (booking.getVehicle() != null) {
			dto.setVehicleId(booking.getVehicle().getVehicleId());
		}

		if (booking.getPayment() != null) {
			dto.setPaymentId(booking.getPayment().getPaymentId());
		}

		return dto;
	}

	// DTO -> Entity
	public static Booking toEntity(BookingDTO dto) {
		if (dto == null) {
			return null;
		}

		Booking booking = new Booking();
		booking.setBookingId(dto.getBookingId());
		booking.setStartDate(dto.getStartDate());
		booking.setEndDate(dto.getEndDate());
		booking.setTotalAmount(dto.getTotalAmount());
		booking.setBookingStatus(dto.getBookingStatus());

		if (dto.getCustomerId() != null) {
			Customer customer = new Customer();
			customer.setCustomerId(dto.getCustomerId());
			booking.setCustomer(customer);
		}

		if (dto.getVehicleId() != null) {
			Vehicle vehicle = new Vehicle();
			vehicle.setVehicleId(dto.getVehicleId());
			booking.setVehicle(vehicle);
		}

		if (dto.getPaymentId() != null) {
			Payment payment = new Payment();
			payment.setPaymentId(dto.getPaymentId());
			booking.setPayment(payment);
		}

		return booking;
	}
}