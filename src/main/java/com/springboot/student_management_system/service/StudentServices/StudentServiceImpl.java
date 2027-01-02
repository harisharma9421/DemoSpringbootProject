package com.springboot.student_management_system.service.StudentServices;

import com.springboot.student_management_system.DTO.AddressDTOs.AddressResponseDTO;
import com.springboot.student_management_system.DTO.CoursesDTOs.CourseResponseDTO;
import com.springboot.student_management_system.DTO.ProjectionDTO.DTOProjection;
import com.springboot.student_management_system.DTO.StudentDTOs.StudentRequestDTO;
import com.springboot.student_management_system.DTO.StudentDTOs.StudentResponseDTO;
import com.springboot.student_management_system.Entity.AddressEntity;
import com.springboot.student_management_system.Entity.CourseEntity;
import com.springboot.student_management_system.Entity.DepartmentEntity;
import com.springboot.student_management_system.Entity.StudentEntity;
import com.springboot.student_management_system.Exceptions.DuplicateEmailException;
import com.springboot.student_management_system.Exceptions.EmailNotFoundException;
import com.springboot.student_management_system.Exceptions.ResourceNotFoundException;
import com.springboot.student_management_system.Exceptions.StudentNotFoundException;
import com.springboot.student_management_system.Projection.StudentProjection;
import com.springboot.student_management_system.Repository.CourseRepository;
import com.springboot.student_management_system.Repository.DepartmentRepository;
import com.springboot.student_management_system.Repository.StudentRepository;
import com.springboot.student_management_system.Specification.StudentSpecification;
import jakarta.persistence.OptimisticLockException;
import lombok.RequiredArgsConstructor;
import org.hibernate.dialect.lock.OptimisticEntityLockException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;
    private final CourseRepository courseRepository;
    StudentEntity student = new StudentEntity();

    //Contructor Injection
    public StudentServiceImpl(StudentRepository studentRepository, DepartmentRepository departmentRepository,
                              CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
        this.courseRepository = courseRepository;
    }
    @Transactional
    @Override
    public StudentResponseDTO saveStudent(StudentRequestDTO dto) {
        if(studentRepository.existsByEmail(dto.getEmail())){
            throw new DuplicateEmailException("Student with the email "+dto.getEmail()+" already exists in database");
        }
        DepartmentEntity department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(()->
                        new ResourceNotFoundException("Department not found with Id: "+dto.getDepartmentId()));

        AddressEntity address = new AddressEntity();
        address.setCity(dto.getAddress().getCity());
        address.setState(dto.getAddress().getState());
        address.setPostalCode(dto.getAddress().getPostalCode());
        address.setAreaName(dto.getAddress().getAreaName());
        address.setHouseNumber(dto.getAddress().getHouseNumber());
        address.setCountry(dto.getAddress().getCountry());
        address.setStreetName(dto.getAddress().getStreetName());
        StudentEntity student = new StudentEntity();
        student.setStudentFirstName(dto.getFirstName());
        student.setStudentLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setCourse(dto.getCourse());
        student.setPassword(dto.getPassword());
        student.setAddress(address);
        student.setDepartmentEntity(department);
        if (dto.getCourseId() != null) {
            student.setCourses(getCoursesByIds(dto.getCourseId()));
        }
        StudentEntity savedStudent = studentRepository.save(student);
        return mapToResponseDTO(savedStudent);
    }

    @Override
    public List<StudentResponseDTO> getAllStudent() {
        return studentRepository.findAllDetails()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public StudentResponseDTO getStudentById(Long Id) {
        StudentEntity student = studentRepository.findById(Id).orElseThrow(()->
                new StudentNotFoundException("Student not found with Id: "+Id));
        if(student == null){
            return null;
        }
        return mapToResponseDTO(student);
    }

    @Override
    public void deleteStudent(Long Id) {
        StudentEntity student = studentRepository.findById(Id).orElseThrow(()->
                new StudentNotFoundException("Student with id "+Id+" already exists in database"));
        student.setDeleted(true);
        studentRepository.save(student);
    }

    @Override
    @Transactional
    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO dto) {
        if (id == null) {
            throw new IllegalArgumentException("Id cannot be null");
        }

        StudentEntity existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id " + id));

        if(existingStudent.getVersion().equals(dto.getVersion())){
            throw new OptimisticLockException("Student was already updated by another user");
        }

        if (dto.getEmail() != null
                && !Objects.equals(existingStudent.getEmail(), dto.getEmail())
                && studentRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateEmailException("Email is already in use: " + dto.getEmail());
        }

        existingStudent.setStudentFirstName(dto.getFirstName());
        existingStudent.setStudentLastName(dto.getLastName());
        existingStudent.setEmail(dto.getEmail());
        existingStudent.setCourse(dto.getCourse());

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            // Encode password here if using Spring Security (e.g., passwordEncoder.encode(dto.getPassword()))
            existingStudent.setPassword(dto.getPassword());
        }

        if (dto.getAddress() != null) {
            AddressEntity address = existingStudent.getAddress();
            if (address == null) {
                address = new AddressEntity();
            }
            address.setCity(dto.getAddress().getCity());
            address.setState(dto.getAddress().getState());
            address.setPostalCode(dto.getAddress().getPostalCode());
            address.setAreaName(dto.getAddress().getAreaName());
            address.setHouseNumber(dto.getAddress().getHouseNumber());
            address.setCountry(dto.getAddress().getCountry());
            address.setStreetName(dto.getAddress().getStreetName());
            existingStudent.setAddress(address);
        }

        if (dto.getDepartmentId() != null) {
            DepartmentEntity department = departmentRepository.findById(dto.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID " + dto.getDepartmentId()));
            existingStudent.setDepartmentEntity(department);
        }

        if (dto.getCourseId() != null) {
            existingStudent.setCourses(getCoursesByIds(dto.getCourseId()));
        }

        StudentEntity updatedStudent = studentRepository.save(existingStudent);
        return mapToResponseDTO(updatedStudent);
    }


    @Override
    public StudentResponseDTO patchStudent(Long Id, StudentRequestDTO dto) {
        StudentEntity existingStudent = studentRepository.findById(Id).orElseThrow(()->
                new StudentNotFoundException("Student with id "+Id+" already exists in Database"));
        if (existingStudent != null) {
            if (dto.getFirstName() != null) {
                existingStudent.setStudentFirstName(dto.getFirstName());
            }
            if (dto.getLastName() != null) {
                existingStudent.setStudentLastName(dto.getLastName());
            }
            if (dto.getEmail() != null) {
                if(studentRepository.existsByEmail(dto.getEmail()) && !existingStudent.getEmail().equals(dto.getEmail())){
                    throw new DuplicateEmailException();
                }
                existingStudent.setEmail(dto.getEmail());
            }
            if (dto.getCourse() != null) {
                existingStudent.setCourse(dto.getCourse());
            }
            if(dto.getPassword() != null){
                existingStudent.setPassword(dto.getPassword());
            }
            if(dto.getAddress() !=null){
                AddressEntity address = existingStudent.getAddress();
                if(address == null){
                    address = new AddressEntity();
                }
                if(dto.getAddress().getCity()!=null){
                    address.setCity(dto.getAddress().getCity());
                }
                if(dto.getAddress().getHouseNumber()!=null){
                    address.setHouseNumber(dto.getAddress().getHouseNumber());
                }
                if(dto.getAddress().getStreetName()!=null){
                    address.setStreetName(dto.getAddress().getStreetName());
                }
                if(dto.getAddress().getAreaName()!=null){
                    address.setAreaName(dto.getAddress().getAreaName());
                }
                if(dto.getAddress().getPostalCode()!=null){
                    address.setPostalCode(dto.getAddress().getPostalCode());
                }
                if(dto.getAddress().getState()!=null){
                    address.setState(dto.getAddress().getState());
                }
                if(dto.getAddress().getCountry()!=null){
                    address.setCountry(dto.getAddress().getCountry());
                }

                existingStudent.setAddress(address);
            }
            if(dto.getDepartmentId()!=null){
                DepartmentEntity department = departmentRepository.findById(dto.getDepartmentId()).orElseThrow(()->
                        new ResourceNotFoundException("Department not found with ID "+dto.getDepartmentId()));
                        existingStudent.setDepartmentEntity(department);
            }
            if (dto.getCourseId() != null) {
                existingStudent.setCourses(getCoursesByIds(dto.getCourseId()));
            }

            StudentEntity updatedStudent = studentRepository.save(existingStudent);
            return mapToResponseDTO(updatedStudent);
        }
        return null;
    }

    @Override
    public StudentResponseDTO getStudentByEmail(String email){
        StudentEntity student = studentRepository.findByEmail(email).
                orElseThrow(()->
                    new EmailNotFoundException("Student not found with Email-Id: "+email)
                );
        return mapToResponseDTO(student);
    }

    @Override
    public Long countStudentByCourse(String courseName) {
        return studentRepository.countStudentByCourse(courseName);
    }

    @Override
    @Transactional
    public void deleteByEmail(String email) {
        StudentEntity student = studentRepository.findByEmail(email).orElseThrow(()->new StudentNotFoundException("Student not found with Email Id: "+email));
        student.setDeleted(true);
        studentRepository.deleteByEmail(email);
    }

    @Override
    public List<StudentResponseDTO> findByFirstNameAndCourse(String studentFirstName, String course) {
        List<StudentEntity> students = studentRepository.findByFirstNameAndCourse(studentFirstName, course);
        return students
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    @Override
    public List<StudentResponseDTO> findByFirstNameContaining(String keyword) {

        List<StudentEntity> students =
                studentRepository.findByStudentFirstNameContainingIgnoreCase(keyword);

        return students.stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    @Override
    public List<StudentResponseDTO> getAllStudentsSortedByFirstNameAsc() {
        List<StudentEntity> students = studentRepository.findAll(
                Sort.by("studentFirstName").ascending()
        );
        return students.stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    @Override
    public List<StudentResponseDTO> getAllStudentsSortedByFirstNameDesc() {
        List<StudentEntity>students = studentRepository.findAll(
                Sort.by("studentFirstName").descending()
        );
        return students.stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    @Override
    public List<StudentResponseDTO> getAllStudentsSortedById() {
        List<StudentEntity> students = studentRepository.findAll(
                Sort.by("studentId").ascending()
        );
        return students.stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    @Override
    public List<StudentResponseDTO> sortByFirstNameAndLastName() {
        Sort sort = Sort.by("studentFirstName")
                .and(Sort.by("studentLastName"));

        List<StudentEntity> students = studentRepository.findAll(sort);
        return students.stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    @Override
    public Page<StudentResponseDTO> getStudentsAccordingToPage(Pageable pageable) {
        Page<StudentEntity> studentPage = studentRepository.findAll(pageable);
        return studentPage.map(this::mapToResponseDTO);
    }

    @Override
    public List<StudentProjection> getStudentProjection() {
        return studentRepository.findBy();
    }

    @Override
    public List<DTOProjection> getStudentDTOProjection() {
        return studentRepository.getStudentProjection();
    }

    @Override
    public List<StudentResponseDTO> searchStudents(String studentFirstName, String studentLastName, String email, String course, String address) {
        Specification<StudentEntity> specification = Specification.allOf(
                StudentSpecification.hasStudentFirstName(studentFirstName),
                StudentSpecification.hasStudentLastName(studentLastName),
                StudentSpecification.hasEmail(email),
                StudentSpecification.hasCourse(course),
                StudentSpecification.hasAddress(address));
        List<StudentEntity>students = studentRepository.findAll(specification);
        return students.stream()
                .map(this::mapToResponseDTO).toList();
    }

    private StudentResponseDTO mapToResponseDTO(StudentEntity student){
        StudentResponseDTO dto = new StudentResponseDTO();
        dto.setId(student.getStudentId());
        dto.setFirstName(student.getStudentFirstName());
        dto.setLastName(student.getStudentLastName());
        dto.setCreatedAt(student.getCreatedAt());
        dto.setUpdatedAt(student.getUpdatedAt());
        dto.setEmail(student.getEmail());
        dto.setCreatedBy(student.getCreatedBy());
        dto.setLastModifiedBy(student.getLastModifiedBy());
        dto.setCourse(student.getCourse());
        AddressResponseDTO addressResponseDTO = new AddressResponseDTO();
        addressResponseDTO.setCity(student.getAddress().getCity());
        addressResponseDTO.setAreaName(student.getAddress().getAreaName());
        addressResponseDTO.setPostalCode(student.getAddress().getPostalCode());
        addressResponseDTO.setState(student.getAddress().getState());
        addressResponseDTO.setCountry(student.getAddress().getCountry());
        dto.setAddressResponseDTO(addressResponseDTO);
        dto.setDepartmentName(student.getDepartmentEntity().getDepartmentName());
        dto.setCourses(student.getCourses().stream()
                .map(this::mapToCourseResponseDTO)
                .toList());
        dto.setVersion(student.getVersion());
        return dto;
    }

    private List<CourseEntity> getCoursesByIds(List<Long> courseIds) {
        Set<Long> requestedCourseIds = new LinkedHashSet<>(courseIds);
        List<CourseEntity> courses = courseRepository.findAllById(requestedCourseIds);
        Set<Long> foundCourseIds = courses.stream()
                .map(CourseEntity::getCourseId)
                .collect(Collectors.toSet());

        requestedCourseIds.removeAll(foundCourseIds);
        if (!requestedCourseIds.isEmpty()) {
            throw new ResourceNotFoundException("Course not found with ID(s): " + requestedCourseIds);
        }
        return new ArrayList<>(courses);
    }


    private CourseResponseDTO mapToCourseResponseDTO(CourseEntity course) {
        CourseResponseDTO dto = new CourseResponseDTO();
        dto.setCourseId(course.getCourseId());
        dto.setCourseName(course.getCourseName());
        dto.setDuration(course.getDuration());
        dto.setFees(course.getFees());
        dto.setInstructorName(course.getInstructorName());
        return dto;
    }
}
