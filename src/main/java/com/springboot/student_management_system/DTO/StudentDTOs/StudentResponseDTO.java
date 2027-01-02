package com.springboot.student_management_system.DTO.StudentDTOs;

import com.springboot.student_management_system.DTO.AddressDTOs.AddressResponseDTO;
import com.springboot.student_management_system.DTO.CoursesDTOs.CourseResponseDTO;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class StudentResponseDTO {
    private Long Id;
    private String firstName;
    private String lastName;
    private String email;
    private AddressResponseDTO addressResponseDTO;
    private String course;
    private String departmentName;
    private List<CourseResponseDTO> courses;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String lastModifiedBy;
    private Long version;
}
