package com.easyride.app.service;

import java.util.List;
import java.util.Optional;

import com.easyride.app.entity.Customer;

public interface ICustomerService {

	Customer saveCustomer(Customer customer);

	List<Customer> getAllCustomers();

	Customer getCustomerById(Long id);

	void deleteCustomer(Long id);
}
