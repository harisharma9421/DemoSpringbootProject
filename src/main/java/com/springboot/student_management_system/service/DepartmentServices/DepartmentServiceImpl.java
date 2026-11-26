package com.springboot.student_management_system.service.DepartmentServices;

import com.springboot.student_management_system.DTO.DepartmentDTOs.DepartmentRequestDTO;
import com.springboot.student_management_system.DTO.DepartmentDTOs.DepartmentResponseDTO;
import com.springboot.student_management_system.DTO.StudentDTOs.StudentResponseDTO;
import com.springboot.student_management_system.Entity.DepartmentEntity;
import com.springboot.student_management_system.Exceptions.DuplicateResourceFoundException;
import com.springboot.student_management_system.Exceptions.ResourceNotFoundException;
import com.springboot.student_management_system.Repository.DepartmentRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService{
    private final DepartmentRepository departmentRepository;

    @Override
    public DepartmentResponseDTO createDepartment(
            @Valid DepartmentRequestDTO dto) {

        String departmentName = dto.getDepartmentName().trim();

        departmentRepository.findByDepartmentNameIgnoreCase(departmentName)
                .ifPresent(department -> {
                    throw new DuplicateResourceFoundException(
                            "Department '" + departmentName
                                    + "' already exists. Please use a different name."
                    );
                });

        DepartmentEntity department = new DepartmentEntity();
        department.setDepartmentName(departmentName);

        DepartmentEntity savedDepartment = departmentRepository.save(department);

        return mapToResponseDto(savedDepartment);
    }


    @Override
    public List<DepartmentResponseDTO> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(this::mapToResponseDto).toList();
    }

    @Override
    public DepartmentResponseDTO getDepartmentById(Long Id) {
        DepartmentEntity department = departmentRepository.findById(Id)
                .orElseThrow(()->
                        new ResourceNotFoundException("Department with the Id not found: "+Id));
        return mapToResponseDto(department);
    }
    private DepartmentResponseDTO mapToResponseDto(DepartmentEntity department){
        DepartmentResponseDTO dto = new DepartmentResponseDTO();
        dto.setDepartmentId(department.getDepartmentId());
        dto.setDepartmentName(department.getDepartmentName());
        List<StudentResponseDTO>students = department.getStudents()
                .stream()
                .map(student->{
                        StudentResponseDTO studentDTO = new StudentResponseDTO();
        studentDTO.setId(student.getStudentId());
        studentDTO.setFirstName(student.getStudentFirstName());
        studentDTO.setLastName(student.getStudentLastName());
        studentDTO.setEmail(student.getEmail());
        studentDTO.setCourse(student.getCourse());
        return studentDTO;
                }).toList();
dto.setStudents(students);
return dto;
    }
}
