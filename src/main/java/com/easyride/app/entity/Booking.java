package com.easyride.app.entity;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Data;
@Entity
@Data
public class Booking {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long bookingId;
private LocalDate startDate;
private LocalDate endDate;
private Double totalAmount;
private String bookingStatus;


@ManyToOne
@JoinColumn(name = "customer_id")
private Customer customer;

@ManyToOne
@JoinColumn(name = "vehicle_id")
private Vehicle vehicle;

@OneToOne(mappedBy = "booking",cascade = CascadeType.ALL)
private Payment payment;
}
