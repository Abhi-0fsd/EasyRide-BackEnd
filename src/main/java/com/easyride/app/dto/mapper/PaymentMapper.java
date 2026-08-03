package com.easyride.app.dto.mapper;

import com.easyride.app.dto.PaymentDTO;
import com.easyride.app.entity.Booking;
import com.easyride.app.entity.Payment;

public class PaymentMapper {

	// Entity -> DTO
	public static PaymentDTO toDTO(Payment payment) {
		if (payment == null) {
			return null;
		}

		PaymentDTO dto = new PaymentDTO();
		dto.setPaymentId(payment.getPaymentId());
		dto.setAmount(payment.getAmount());
		dto.setPaymentMethod(payment.getPaymentMethod());
		dto.setPaymentStatus(payment.getPaymentStatus());
		dto.setPaymentDate(payment.getPaymentDate());

		if (payment.getBooking() != null) {
			dto.setBookingId(payment.getBooking().getBookingId());
		}

		return dto;
	}

	// DTO -> Entity
	public static Payment toEntity(PaymentDTO dto) {
		if (dto == null) {
			return null;
		}

		Payment payment = new Payment();
		payment.setPaymentId(dto.getPaymentId());
		payment.setAmount(dto.getAmount());
		payment.setPaymentMethod(dto.getPaymentMethod());
		payment.setPaymentStatus(dto.getPaymentStatus());
		payment.setPaymentDate(dto.getPaymentDate());

		if (dto.getBookingId() != null) {
			Booking booking = new Booking();
			booking.setBookingId(dto.getBookingId());
			payment.setBooking(booking);
		}

		return payment;
	}
}
