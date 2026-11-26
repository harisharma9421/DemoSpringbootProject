package com.springboot.student_management_system.DTO.DepartmentDTOs;

import com.springboot.student_management_system.DTO.StudentDTOs.StudentResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentResponseDTO {
    private Long departmentId;
    private String departmentName;
    private List<StudentResponseDTO> students;
}
