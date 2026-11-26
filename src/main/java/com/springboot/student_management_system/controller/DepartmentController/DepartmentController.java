package com.springboot.student_management_system.controller.DepartmentController;

import com.springboot.student_management_system.DTO.DepartmentDTOs.DepartmentRequestDTO;
import com.springboot.student_management_system.DTO.DepartmentDTOs.DepartmentResponseDTO;
import com.springboot.student_management_system.Payload.APIResponse;
import com.springboot.student_management_system.service.DepartmentServices.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;
    @PostMapping("/createDepartment")
    public ResponseEntity<APIResponse<DepartmentResponseDTO>>createDepartment(@Valid @RequestBody DepartmentRequestDTO requestDTO){
        DepartmentResponseDTO response = departmentService.createDepartment(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.CREATED.value(),
                "Department Created Successfully",
                response
        ));
    }

    @GetMapping("/getAllDepartments")
    public ResponseEntity<APIResponse<List<DepartmentResponseDTO>>>getAllDepartments(){
        List<DepartmentResponseDTO> response = departmentService.getAllDepartments();
        return ResponseEntity.status(HttpStatus.OK).body(new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Departments fetched successfully",
                response
        ));
    }

    @GetMapping("/getDepartmentById/{Id}")
    public ResponseEntity<APIResponse<DepartmentResponseDTO>>getDepartmentById(@PathVariable Long Id){
        DepartmentResponseDTO response = departmentService.getDepartmentById(Id);
        return ResponseEntity.status(HttpStatus.OK).body(new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Department with Id "+Id+" fetched successfully",
                response
        ));
    }
}
