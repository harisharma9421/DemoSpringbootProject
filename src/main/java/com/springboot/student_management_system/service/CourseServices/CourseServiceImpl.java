package com.springboot.student_management_system.service.CourseServices;

import com.springboot.student_management_system.DTO.CoursesDTOs.CourseRequestDTO;
import com.springboot.student_management_system.DTO.CoursesDTOs.CourseResponseDTO;
import com.springboot.student_management_system.Entity.CourseEntity;
import com.springboot.student_management_system.Exceptions.ResourceNotFoundException;
import com.springboot.student_management_system.Repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    @Override
    public CourseResponseDTO createCourse(CourseRequestDTO dto) {
        CourseEntity course = new CourseEntity();
        course.setCourseName(dto.getCourseName());
        course.setDuration(dto.getDuration());
        course.setFees(dto.getFees());
        course.setInstructorName(dto.getInstructorName());
        CourseEntity savedCourse = courseRepository.save(course);
        return mappedToResponseDTO(savedCourse);
    }

    @Override
    public List<CourseResponseDTO> getAllCourses() {
        return courseRepository.findAll()
                .stream()
                .map(this::mappedToResponseDTO)
                .toList();
    }

    @Override
    public CourseResponseDTO getCourseById(Long courseId) {
        CourseEntity course = courseRepository.findById(courseId).orElseThrow(()->
                        new ResourceNotFoundException("Course not found with ID: "+courseId));
        return mappedToResponseDTO(course);
    }

    private CourseResponseDTO mappedToResponseDTO(CourseEntity course){
        CourseResponseDTO responseDTO = new CourseResponseDTO();
        responseDTO.setCourseId(course.getCourseId());
        responseDTO.setCourseName(course.getCourseName());
        responseDTO.setDuration(course.getDuration());
        responseDTO.setFees(course.getFees());
        responseDTO.setInstructorName(course.getInstructorName());
        return responseDTO;
    }
}
