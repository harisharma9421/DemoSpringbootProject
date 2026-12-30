package com.springboot.student_management_system.DTO.ProjectionDTO;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class DTOProjection {
    private String studentFirstName;
    private String studentLastName;
    private String email;
}
