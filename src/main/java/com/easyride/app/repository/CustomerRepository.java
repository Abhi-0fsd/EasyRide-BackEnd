package com.easyride.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.easyride.app.entity.Customer;
import com.easyride.app.entity.User;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

	 Optional<Customer> findByUser(User user);
}
