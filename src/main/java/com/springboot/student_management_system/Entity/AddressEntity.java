package com.springboot.student_management_system.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "addresses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class AddressEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;
    private String HouseNumber;
    private String streetName;
    private String AreaName;
    private String city;
    private String postalCode;
    private String State;
    private String country;
    @OneToOne(mappedBy = "address")
    private StudentEntity student;
}
