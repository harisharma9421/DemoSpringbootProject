package com.springboot.student_management_system.service.StudentServices;

import com.springboot.student_management_system.DTO.ProjectionDTO.DTOProjection;
import com.springboot.student_management_system.DTO.StudentDTOs.StudentRequestDTO;
import com.springboot.student_management_system.DTO.StudentDTOs.StudentResponseDTO;
import com.springboot.student_management_system.Projection.StudentProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
public interface StudentService {
    StudentResponseDTO saveStudent(StudentRequestDTO dto);
    List<StudentResponseDTO> getAllStudent();
    StudentResponseDTO getStudentById(Long Id);
    void deleteStudent(Long Id);
    StudentResponseDTO updateStudent(Long Id, StudentRequestDTO dto);
    StudentResponseDTO patchStudent(Long Id, StudentRequestDTO dto);
    StudentResponseDTO getStudentByEmail(String Email);
    Long countStudentByCourse(String courseName);
    void deleteByEmail(String email);
    List<StudentResponseDTO>findByFirstNameAndCourse(String studentFirstName, String course);
    List<StudentResponseDTO> findByFirstNameContaining(String keyword);
    List<StudentResponseDTO>getAllStudentsSortedByFirstNameAsc();
    List<StudentResponseDTO>getAllStudentsSortedByFirstNameDesc();
    List<StudentResponseDTO>getAllStudentsSortedById();
    List<StudentResponseDTO>sortByFirstNameAndLastName();
    Page<StudentResponseDTO> getStudentsAccordingToPage(Pageable pageable);
    List<StudentProjection>getStudentProjection();
    List<DTOProjection>getStudentDTOProjection();
    List<StudentResponseDTO>searchStudents(String studentFirstName, String studentLastName, String email, String course, String address);
}
