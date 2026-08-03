package com.easyride.app.dto;

import lombok.Data;

@Data
public class CustomerDTO {

    private Long customerId;
    private String name;
    private String phone;
    private String address;
    private String drivingLicenseNo;

}
