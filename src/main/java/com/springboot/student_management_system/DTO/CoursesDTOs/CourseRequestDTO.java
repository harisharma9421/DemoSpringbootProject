package com.springboot.student_management_system.DTO.CoursesDTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CourseRequestDTO {
    @NotBlank(message = "Course name is required")
    private String courseName;

    @NotBlank(message = "Course duration is required")
    private String duration;

    @NotNull(message = "Course fees is mandatory")
    private Double fees;

    @NotBlank(message = "Instructor for the course is required")
    private String instructorName;
}
