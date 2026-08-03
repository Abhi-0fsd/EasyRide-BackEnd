package com.easyride.app.controller;

import java.util.List;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import com.easyride.app.entity.Customer;
import com.easyride.app.response.APIResponse;
import com.easyride.app.service.CustomerService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("api/customer")
@CrossOrigin(origins = "http://localhost:4200")
public class CustomerController {

	@Autowired
	private CustomerService customerService;
	@PostMapping
	public Customer saveCustomer(@RequestBody Customer customer) {
		return customerService.saveCustomer(customer);
	}

	@GetMapping
	public List<Customer> getAllCustomers() {
		return customerService.getAllCustomers();
	}

	@GetMapping("/{id}")
	public ResponseEntity<APIResponse> getCustomerById(@PathVariable Long id) {
 
		return 
		 ResponseEntity
		 .status(HttpStatus.FOUND)
		 .body(new APIResponse("Customer Found", customerService.getCustomerById(id)));
	
	}
	
	
	@PutMapping("/{id}")
	public ResponseEntity<APIResponse>  updateCustomer(@PathVariable Long id, @RequestBody Customer customer )
	{
		return  new ResponseEntity<>(new APIResponse("Customer Found", customerService.updateCustomer(id,customer)), HttpStatus.ACCEPTED) ;
		
		
	}

	@DeleteMapping("/{id}")
	public String deleteCustomer(@PathVariable Long id) {
		customerService.deleteCustomer(id);
		return "Customer Deleted Successfully";
	}
	
	
	
}
