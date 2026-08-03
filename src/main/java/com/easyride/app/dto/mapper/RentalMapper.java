package com.easyride.app.dto.mapper;

import com.easyride.app.dto.RentalDTO;
import com.easyride.app.entity.Customer;
import com.easyride.app.entity.Invoice;
import com.easyride.app.entity.Rental;
import com.easyride.app.entity.Vehicle;

public class RentalMapper {

	// Entity -> DTO
	public static RentalDTO toDTO(Rental rental) {
		if (rental == null) {
			return null;
		}

		RentalDTO dto = new RentalDTO();
		dto.setRentalId(rental.getRentalId());
		dto.setStartDate(rental.getStartDate());
		dto.setEndDate(rental.getEndDate());
		dto.setTotalAmount(rental.getTotalAmount());
		dto.setRentalStatus(rental.getRentalStatus());

		if (rental.getCustomer() != null) {
			dto.setCustomerId(rental.getCustomer().getCustomerId());
		}

		if (rental.getVehicle() != null) {
			dto.setVehicleId(rental.getVehicle().getVehicleId());
		}

		if (rental.getInvoice() != null) {
			dto.setInvoiceId(rental.getInvoice().getInvoiceId());
		}

		return dto;
	}

	// DTO -> Entity
	public static Rental toEntity(RentalDTO dto) {
		if (dto == null) {
			return null;
		}

		Rental rental = new Rental();
		rental.setRentalId(dto.getRentalId());
		rental.setStartDate(dto.getStartDate());
		rental.setEndDate(dto.getEndDate());
		rental.setTotalAmount(dto.getTotalAmount());
		rental.setRentalStatus(dto.getRentalStatus());

		if (dto.getCustomerId() != null) {
			Customer customer = new Customer();
			customer.setCustomerId(dto.getCustomerId());
			rental.setCustomer(customer);
		}

		if (dto.getVehicleId() != null) {
			Vehicle vehicle = new Vehicle();
			vehicle.setVehicleId(dto.getVehicleId());
			rental.setVehicle(vehicle);
		}

		if (dto.getInvoiceId() != null) {
			Invoice invoice = new Invoice();
			invoice.setInvoiceId(dto.getInvoiceId());
			rental.setInvoice(invoice);
		}

		return rental;
	}
}
