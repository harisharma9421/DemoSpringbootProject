package com.springboot.student_management_system.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "students")
@NoArgsConstructor
@AllArgsConstructor

public class StudentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;
    private String studentFirstName;
    private String studentLastName;
    private String email;
    private String course;
    private String password;
    private LocalDateTime createdAt;
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "addressId")
    private AddressEntity address;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "departmentId")
    private DepartmentEntity departmentEntity;
    @ManyToMany
            @JoinTable(
                    name = "student_courses",
                    joinColumns = @JoinColumn(name = "student_id"),
                    inverseJoinColumns = @JoinColumn(name = "course_id"),
                    uniqueConstraints = @UniqueConstraint(
                            name = "uk_student_courses_student_course",
                            columnNames = {"student_id", "course_id"}
                    )
            )
    List<CourseEntity> courses = new ArrayList<>();
}
