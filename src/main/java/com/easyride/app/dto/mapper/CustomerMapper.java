package com.easyride.app.dto.mapper;

import com.easyride.app.dto.CustomerDTO;
import com.easyride.app.entity.Customer;

public class CustomerMapper {

    // Entity -> DTO
    public static CustomerDTO toDTO(Customer customer) {
        if (customer == null) {
            return null;
        }

        CustomerDTO dto = new CustomerDTO();
        dto.setCustomerId(customer.getCustomerId());
        dto.setName(customer.getName());
        dto.setPhone(customer.getPhone());
        dto.setAddress(customer.getAddress());
        dto.setDrivingLicenseNo(customer.getDrivingLicenseNo());

        return dto;
    }

    // DTO -> Entity
    public static Customer toEntity(CustomerDTO dto) {
        if (dto == null) {
            return null;
        }

        Customer customer = new Customer();
        customer.setCustomerId(dto.getCustomerId());
        customer.setName(dto.getName());
        customer.setPhone(dto.getPhone());
        customer.setAddress(dto.getAddress());
        customer.setDrivingLicenseNo(dto.getDrivingLicenseNo());

        return customer;
    }
}