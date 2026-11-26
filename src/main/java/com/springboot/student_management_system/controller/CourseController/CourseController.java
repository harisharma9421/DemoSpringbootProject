package com.springboot.student_management_system.controller.CourseController;

import com.springboot.student_management_system.DTO.CoursesDTOs.CourseRequestDTO;
import com.springboot.student_management_system.DTO.CoursesDTOs.CourseResponseDTO;
import com.springboot.student_management_system.Entity.CourseEntity;
import com.springboot.student_management_system.Payload.APIResponse;
import com.springboot.student_management_system.service.CourseServices.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor

public class CourseController {
    private final CourseService courseService;

    @PostMapping("/saveCourse")
    public ResponseEntity<APIResponse<CourseResponseDTO>>createCourse(@Valid @RequestBody CourseRequestDTO course){
        CourseResponseDTO response = courseService.createCourse(course);
        return ResponseEntity.status(HttpStatus.CREATED).body(new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.CREATED.value(),
                "Course Created successfully",
                response
        ));
    }

    @GetMapping("/getAllCourses")
    public ResponseEntity<APIResponse<List<CourseResponseDTO>>>getAllCourses(){
        List<CourseResponseDTO> response = courseService.getAllCourses();
        return ResponseEntity.status(HttpStatus.OK).body(new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "All Courses fetched successfully",
                response
        ));
    }

    @GetMapping("/getCourseById/{courseId}")
    public ResponseEntity<APIResponse<CourseResponseDTO>>getCourseById(@PathVariable Long courseId){
        CourseResponseDTO response = courseService.getCourseById(courseId);
        return ResponseEntity.status(HttpStatus.OK).body(new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Course fetched with ID: "+courseId,
                response
        ));
    }
}
