package com.easyride.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.easyride.app.entity.Payment;
import com.easyride.app.repository.PaymentRepository;

@Service
public class PaymentService implements IPaymentService {

	@Autowired
	private PaymentRepository paymentRepository;

	@Override
	public Payment savePayment(Payment payment) {
		return paymentRepository.save(payment);
	}

	@Override
	public List<Payment> getAllPayments() {
		return paymentRepository.findAll();
	}

	@Override
	public Optional <Payment> getPaymentById(Long id) {
		return paymentRepository.findById(id);
	}

	@Override
	public void deletePayment(Long id) {
		paymentRepository.deleteById(id);
	}

	


	public Object updatePayment(Long id, Payment payment) {
		// TODO Auto-generated method stub
		return null;
	}
}
