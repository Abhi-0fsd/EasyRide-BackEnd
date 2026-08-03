package com.easyride.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.easyride.app.entity.Invoice;

public interface InvoiceRepository extends JpaRepository<Invoice,Long> {

}
