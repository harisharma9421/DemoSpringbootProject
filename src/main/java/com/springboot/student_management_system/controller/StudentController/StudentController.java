package com.springboot.student_management_system.controller.StudentController;

import com.springboot.student_management_system.DTO.ProjectionDTO.DTOProjection;
import com.springboot.student_management_system.DTO.StudentDTOs.StudentRequestDTO;
import com.springboot.student_management_system.DTO.StudentDTOs.StudentResponseDTO;
import com.springboot.student_management_system.Payload.APIResponse;
import com.springboot.student_management_system.Projection.StudentProjection;
import com.springboot.student_management_system.service.StudentServices.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/saveStudent")
    public ResponseEntity<APIResponse<StudentResponseDTO>> saveStudent(@Valid @RequestBody StudentRequestDTO student){
        StudentResponseDTO savedStudent = studentService.saveStudent(student);
        APIResponse<StudentResponseDTO> response = new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Student saved successfully in database",
                savedStudent
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/getStudent/{id}")
    public ResponseEntity<APIResponse<StudentResponseDTO>> getStudentById(@PathVariable Long id){
        StudentResponseDTO student = studentService.getStudentById(id);
        APIResponse<StudentResponseDTO> response = new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Student with id "+id+" retreived successfully",
                student
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/getAllStudents")
    public ResponseEntity<APIResponse<List<StudentResponseDTO>>> getAllStudents(){
        List<StudentResponseDTO> students = studentService.getAllStudent();
        APIResponse<List<StudentResponseDTO>>response = new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Student Fetched Successfully",
                students
        );
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/patchStudent/{id}")
    public ResponseEntity<APIResponse<StudentResponseDTO>> patchStudent(@PathVariable Long id, @RequestBody StudentRequestDTO student){
        StudentResponseDTO studentData = studentService.patchStudent(id, student);
        APIResponse<StudentResponseDTO> response = new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Student with id "+id+" patched successfully",
                studentData
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/updateStudent/{id}")
    public ResponseEntity<APIResponse<StudentResponseDTO>> updateStudent(@Valid @PathVariable Long id, @RequestBody StudentRequestDTO student){
        StudentResponseDTO studentData = studentService.updateStudent(id, student);
        APIResponse<StudentResponseDTO> response = new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Student with id "+id+" updated successfully",
                studentData
        );
       return ResponseEntity.ok(response);
    }

    @DeleteMapping("/deleteStudent/{id}")
    public ResponseEntity<APIResponse<Object>> deleteStudentById(@PathVariable Long id){
        studentService.deleteStudent(id);
        APIResponse<Object>response = new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Student deleted successfully",
                null
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("getStudentByEmail/{emailId}")
    public ResponseEntity<APIResponse<StudentResponseDTO>>getStudentByEmailId(@PathVariable String emailId){
        StudentResponseDTO student = studentService.getStudentByEmail(emailId);
        APIResponse<StudentResponseDTO>response = new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Student with Email Id "+emailId+" fetched successfully",
                student
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/getStudentCountCourse")
    public ResponseEntity<APIResponse<Long>> getStudentCountByCourse(@RequestParam String courseName){
        Long count = studentService.countStudentByCourse(courseName);
        return ResponseEntity.ok(
                new APIResponse<>(
                        LocalDateTime.now(),
                        true,
                        HttpStatus.OK.value(),
                        "Student Count fetched successfully",
                        count
                )
        );
    }

    @DeleteMapping("/deleteByEmail/{email}")
    public ResponseEntity<APIResponse<String>>deleteByEmailId(@PathVariable String email){
        studentService.deleteByEmail(email);
        return ResponseEntity.ok(new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Student deleted with Email ID "+email,
                null
        ));
    }

    @GetMapping("/search")
    public ResponseEntity<APIResponse<List<StudentResponseDTO>>>findByFirstNameAndCourse(@RequestParam String studentFirstName, @RequestParam String courses){
        List<StudentResponseDTO> students = studentService.findByFirstNameAndCourse(studentFirstName, courses);
        return ResponseEntity.ok(new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Student fetched with first name as "+studentFirstName+" and course as "+courses+".",
                students
        ));

    }

    @GetMapping("/searchByKeyword")
    public ResponseEntity<APIResponse<List<StudentResponseDTO>>>getStudentByFirstNameKeyword(@RequestParam String keyword){
        List<StudentResponseDTO>students = studentService.findByFirstNameContaining(keyword);
        return ResponseEntity.ok(new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Students containing "+keyword+" fetched successfully!",
                students
        ));
    }

    @GetMapping("/getStudentsSortedByName")
    public ResponseEntity<APIResponse<List<StudentResponseDTO>>>getStudentsSortedByFirstNameAsc(){
        List<StudentResponseDTO>students = studentService.getAllStudentsSortedByFirstNameAsc();
        return ResponseEntity.ok(new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Students with the name sorted in ASCENDING order fetched successfully",
                students
        ));
    }
    @GetMapping("/getStudentsSortedByNameDesc")
    public ResponseEntity<APIResponse<List<StudentResponseDTO>>>getStudentsSortedByFirstNameDesc(){
        List<StudentResponseDTO>students = studentService.getAllStudentsSortedByFirstNameDesc();
        return ResponseEntity.ok(new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Students with the name sorted in DESCENDING order fetched successfully",
                students
        ));
    }
    @GetMapping("/getStudentsSortedById")
    public ResponseEntity<APIResponse<List<StudentResponseDTO>>>getStudentSortedById() {
        List<StudentResponseDTO> students = studentService.getAllStudentsSortedById();
        return ResponseEntity.ok(new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Students fetched with sorted ID in ascending order",
                students
        ));
    }

    @GetMapping("/fetchByNameAndSurname")
    public ResponseEntity<APIResponse<List<StudentResponseDTO>>>getStudentSortedByNameAndSurname(){
        List<StudentResponseDTO>students = studentService.sortByFirstNameAndLastName();
        return ResponseEntity.ok(new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Students sorted with name and surname successfully fetched",
                students
        ));
    }

    @GetMapping("/getStudentsByPages")
    public ResponseEntity<APIResponse<Page<StudentResponseDTO>>>getStudentsByPages(Pageable pageable){
        Page<StudentResponseDTO> studentsPage = studentService.getStudentsAccordingToPage(pageable);
        return ResponseEntity.ok(new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Students fetched with page number: "+pageable.getPageNumber()+" and size: "+pageable.getPageSize()+".",
                studentsPage
        ));
    }

    @GetMapping("/studentsProjection")
    public ResponseEntity<APIResponse<List<StudentProjection>>>getStudentProjection(){
        List<StudentProjection> studentProjections = studentService.getStudentProjection();
        return ResponseEntity.ok(new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Students with the projection fetched successfully!!",
                studentProjections
        ));
    }

    @GetMapping("/studentsDTOProjection")
    public ResponseEntity<APIResponse<List<DTOProjection>>>getStudentDTOProjection(){
        List<DTOProjection> studentDTOProjection = studentService.getStudentDTOProjection();
        return ResponseEntity.ok(new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Student feteched successfully with DTO Projection",
                studentDTOProjection
        ));
    }

    @GetMapping("/searchStudents/specifications")
    public ResponseEntity<APIResponse<List<StudentResponseDTO>>>searchStudents(
            @RequestParam(required = false)String studentFirstName,
            @RequestParam(required = false)String studentLastName,
            @RequestParam(required = false)String email,
            @RequestParam(required = false)String course,
            @RequestParam(required = false)String address
            ){
        List<StudentResponseDTO>students = studentService.searchStudents(studentFirstName, studentLastName,email,course,address);
        return ResponseEntity.ok(new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Student fetched with proper filters",
                students
        ));
    }

}
