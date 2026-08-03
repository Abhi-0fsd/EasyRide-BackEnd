package com.easyride.app.service;

import java.util.List;
import java.util.Optional;

import com.easyride.app.entity.Payment;

public interface IPaymentService {

	Payment savePayment(Payment payment);

	List<Payment> getAllPayments();

	Optional<Payment> getPaymentById(Long id);

	void deletePayment(Long id);
}

