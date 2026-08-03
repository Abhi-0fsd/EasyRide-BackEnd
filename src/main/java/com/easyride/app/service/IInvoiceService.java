package com.easyride.app.service;

import java.util.List;
import java.util.Optional;

import com.easyride.app.entity.Invoice;

public interface IInvoiceService {

	Invoice saveInvoice(Invoice invoice);

	List<Invoice> getAllInvoices();

	Optional<Invoice> getInvoiceById(Long id);

	void deleteInvoice(Long id);
}

