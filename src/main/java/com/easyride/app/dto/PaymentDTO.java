package com.easyride.app.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class PaymentDTO {
	private Long paymentId;
	private Double amount;
	private String paymentMethod;
	private String paymentStatus;
	private LocalDate paymentDate;

	private Long bookingId;

}
