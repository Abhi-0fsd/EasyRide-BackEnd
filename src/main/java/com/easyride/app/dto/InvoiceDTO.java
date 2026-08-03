package com.easyride.app.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class InvoiceDTO {

    private Long invoiceId;
    private Double amount;
    private LocalDate invoiceDate;
    private String paymentMethod;
    private String paymentStatus;

    private Long rentalId;

}
