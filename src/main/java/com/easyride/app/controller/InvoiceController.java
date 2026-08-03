package com.easyride.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import com.easyride.app.entity.Customer;
import com.easyride.app.entity.Invoice;
import com.easyride.app.entity.User;
import com.easyride.app.response.APIResponse;
import com.easyride.app.service.InvoiceService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/invoice")
public class InvoiceController {

	@Autowired
	private InvoiceService invoiceService;

	@PostMapping
	public Invoice saveInvoice(@RequestBody Invoice invoice) {
		return invoiceService.saveInvoice(invoice);
	}

	@GetMapping
	public List<Invoice> getAllInvoices() {
		return invoiceService.getAllInvoices();
	}

	@GetMapping("/{id}")
	public ResponseEntity<APIResponse> getInvoiceById(@PathVariable Long id) {
		return invoiceService.getInvoiceById(id)
				.map(existingInvoice -> ResponseEntity.status(HttpStatus.FOUND)
						.body(new APIResponse("Invoice Found", existingInvoice)))
				.orElseGet(() -> new ResponseEntity<APIResponse>(new APIResponse("Invoice Not Found", null),
						HttpStatus.NOT_FOUND));

	}

	@PutMapping("/{id}")
	public ResponseEntity<APIResponse> updateInvoice(@PathVariable Long id, @RequestBody Invoice invoice) {

		return new ResponseEntity<>(new APIResponse("Invoice Found", invoiceService.updateInvoice(id, invoice)),
				HttpStatus.ACCEPTED);
	}

	@DeleteMapping("/{id}")
	public String deleteInvoice(@PathVariable Long id) {
		invoiceService.deleteInvoice(id);
		return "Invoice Deleted Successfully";
	}
	
	@GetMapping("/token")
	public CsrfToken getToken(HttpServletRequest request)
	{
		return (CsrfToken) request.getAttribute("_csrf");
	}
}
