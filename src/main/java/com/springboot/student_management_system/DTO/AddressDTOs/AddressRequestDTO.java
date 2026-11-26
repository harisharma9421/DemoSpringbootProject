package com.springboot.student_management_system.DTO.AddressDTOs;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddressRequestDTO {
    @NotBlank(message = "City is required")
    private String city;
    @NotBlank(message = "State is required")
    private String State;
    @NotBlank(message = "Country is required")
    private String country;
    private String HouseNumber;
    @NotBlank(message = "Street Name is required")
    private String streetName;
    private String AreaName;
    @NotBlank(message = "Postal Code is required")
    private String postalCode;
}
