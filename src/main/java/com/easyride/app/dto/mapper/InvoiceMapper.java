package com.easyride.app.dto.mapper;

import com.easyride.app.dto.InvoiceDTO;
import com.easyride.app.entity.Invoice;
import com.easyride.app.entity.Rental;

public class InvoiceMapper {

	// Entity -> DTO
	public static InvoiceDTO toDTO(Invoice invoice) {
		if (invoice == null) {
			return null;
		}

		InvoiceDTO dto = new InvoiceDTO();
		dto.setInvoiceId(invoice.getInvoiceId());
		dto.setAmount(invoice.getAmount());
		dto.setInvoiceDate(invoice.getInvoiceDate());
		dto.setPaymentMethod(invoice.getPaymentMethod());
		dto.setPaymentStatus(invoice.getPaymentStatus());

		if (invoice.getRental() != null) {
			dto.setRentalId(invoice.getRental().getRentalId());
		}

		return dto;
	}

	// DTO -> Entity
	public static Invoice toEntity(InvoiceDTO dto) {
		if (dto == null) {
			return null;
		}

		Invoice invoice = new Invoice();
		invoice.setInvoiceId(dto.getInvoiceId());
		invoice.setAmount(dto.getAmount());
		invoice.setInvoiceDate(dto.getInvoiceDate());
		invoice.setPaymentMethod(dto.getPaymentMethod());
		invoice.setPaymentStatus(dto.getPaymentStatus());

		if (dto.getRentalId() != null) {
			Rental rental = new Rental();
			rental.setRentalId(dto.getRentalId());
			invoice.setRental(rental);
		}

		return invoice;
	}
}