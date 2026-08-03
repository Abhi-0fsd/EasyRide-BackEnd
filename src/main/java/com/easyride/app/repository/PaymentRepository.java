package com.easyride.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.easyride.app.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment,Long> {

}
