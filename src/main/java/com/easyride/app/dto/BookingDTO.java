package com.easyride.app.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class BookingDTO {

	private Long bookingId;
	private LocalDate startDate;
	private LocalDate endDate;
	private Double totalAmount;
	private String bookingStatus;

	private Long customerId;
	private Long vehicleId;
	private Long paymentId;

}
