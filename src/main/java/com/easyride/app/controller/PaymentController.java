package com.easyride.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import com.easyride.app.entity.Payment;
import com.easyride.app.entity.User;
import com.easyride.app.response.APIResponse;
import com.easyride.app.service.PaymentService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

	@Autowired
	private PaymentService paymentService;

	@PostMapping
	public Payment savePayment(@RequestBody Payment payment) {
		return paymentService.savePayment(payment);
	}

	@GetMapping
	public List<Payment> getAllPayments() {
		return paymentService.getAllPayments();
	}

	@GetMapping("/{id}")
	public ResponseEntity<APIResponse> getPaymentById(@PathVariable Long id) {

		return paymentService.getPaymentById(id)
				.map(existingPayment -> ResponseEntity.status(HttpStatus.FOUND)
						.body(new APIResponse("Payment Found", existingPayment)))
				.orElseGet(
						() -> new ResponseEntity<>(new APIResponse("Payment Not Found", null), HttpStatus.NOT_FOUND));
	}

	@PutMapping("/{id}")
	public ResponseEntity<APIResponse> updatePayment(@PathVariable Long id, @RequestBody Payment payment) {

		return new ResponseEntity<>(new APIResponse("Payment Found", paymentService.updatePayment(id, payment)),
				HttpStatus.ACCEPTED);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<APIResponse> deletePayment(@PathVariable Long id) {

		paymentService.deletePayment(id);

		return new ResponseEntity<>(new APIResponse("Payment Deleted Successfully", null), HttpStatus.OK);
	}
	
	@GetMapping("/token")
	public CsrfToken getToken(HttpServletRequest request)
	{
		return (CsrfToken) request.getAttribute("_csrf");
	}
}