package com.springboot.student_management_system.service.CourseServices;

import com.springboot.student_management_system.DTO.CoursesDTOs.CourseRequestDTO;
import com.springboot.student_management_system.DTO.CoursesDTOs.CourseResponseDTO;

import java.util.List;

public interface CourseService {
    CourseResponseDTO createCourse(CourseRequestDTO dto);
    List<CourseResponseDTO> getAllCourses();
    CourseResponseDTO getCourseById(Long courseId);
}
