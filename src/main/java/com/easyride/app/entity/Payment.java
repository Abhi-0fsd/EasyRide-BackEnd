package com.easyride.app.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Payment {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long paymentId;
	private Double amount;
	private String paymentMethod;
	private String paymentStatus;
	private LocalDate paymentDate;
	
	@OneToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;


}
