package com.easyride.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.easyride.app.entity.Customer;
import com.easyride.app.entity.Role;
import com.easyride.app.entity.User;
import com.easyride.app.exception.ResourceNotFoundException;
import com.easyride.app.repository.CustomerRepository;

@Service
public class CustomerService implements ICustomerService {

	@Autowired
	private CustomerRepository customerRepository;
	

	@Autowired
	private UserService userService;
	
	@Autowired
	private PasswordEncoder passEncoder;

	@Override
	public Customer saveCustomer(Customer customer) {
		
		User user = new User();
		user.setUsername(customer.getEmail());
		user.setPassword(passEncoder.encode("123"));
		user.setRole(Role.CUSTOMER);
		user=userService.saveUser(user);
		customer.setUser(user);
		
		
		return customerRepository.save(customer);
	}

	@Override
	public List<Customer> getAllCustomers() {
		return customerRepository.findAll();
	}

	@Override
	public Customer getCustomerById(Long id) {
		return customerRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer Not Found"));
	}

	@Override
	public void deleteCustomer(Long id) {
		customerRepository.deleteById(id);
	}

	public Customer updateCustomer(Long id, Customer customer) {
		
	Customer existingCustomer=getCustomerById(id);
	
	existingCustomer.setName(customer.getName());
	existingCustomer.setAddress(customer.getAddress());
	existingCustomer.setPhone(customer.getPhone());
	existingCustomer.setDrivingLicenseNo(customer.getDrivingLicenseNo());
	
	return customerRepository.save(existingCustomer);
		
	}
	
	public Optional<Customer> getCustomerByUser(User user)
	{
		return customerRepository.findByUser(user);
	}
}
