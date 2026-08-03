package com.easyride.app.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class RentalDTO {

	private Long rentalId;
	private LocalDate startDate;
	private LocalDate endDate;
	private Double totalAmount;
	private String rentalStatus;

	private Long customerId;
	private Long vehicleId;
	private Long invoiceId;

}
