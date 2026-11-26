package com.springboot.student_management_system.DTO.DepartmentDTOs;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DepartmentRequestDTO {
    @NotBlank(message = "Department name is mandatory")
    @Column(unique = true)
    @Size(max = 100, message = "Department name's length cant exceed to 100 characters")
    private String departmentName;
}
