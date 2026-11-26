package com.springboot.student_management_system.DTO.AddressDTOs;

import lombok.Data;

@Data
public class AddressResponseDTO {
    private String areaName;
    private String city;
    private String state;
    private String country;
    private String postalCode;
}
