package com.springboot.student_management_system.service.DepartmentServices;

import com.springboot.student_management_system.DTO.DepartmentDTOs.DepartmentRequestDTO;
import com.springboot.student_management_system.DTO.DepartmentDTOs.DepartmentResponseDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface DepartmentService {
    DepartmentResponseDTO createDepartment(@Valid DepartmentRequestDTO dto);
    List<DepartmentResponseDTO> getAllDepartments();
    DepartmentResponseDTO getDepartmentById(Long Id);
}
