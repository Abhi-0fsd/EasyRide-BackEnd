package com.easyride.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.easyride.app.entity.Invoice;
import com.easyride.app.repository.InvoiceRepository;

@Service
public class InvoiceService implements IInvoiceService {

	@Autowired
	private InvoiceRepository invoiceRepository;

	@Override
	public Invoice saveInvoice(Invoice invoice) {
		return invoiceRepository.save(invoice);
	}

	@Override
	public List<Invoice> getAllInvoices() {
		return invoiceRepository.findAll();
	}

	@Override
	public Optional <Invoice> getInvoiceById(Long id) {
		return invoiceRepository.findById(id);
	}

	@Override
	public void deleteInvoice(Long id) {
		invoiceRepository.deleteById(id);
	}

	public Object updateInvoice(Long id, Invoice invoice) {
		// TODO Auto-generated method stub
		return null;
	}
}
