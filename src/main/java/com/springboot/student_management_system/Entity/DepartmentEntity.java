package com.springboot.student_management_system.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Departments")
public class DepartmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long departmentId;
    @Column(nullable = false, length = 100, unique = true)
    private String departmentName;
    //Because one department can have multiple students
    @OneToMany(mappedBy = "departmentEntity")
    List<StudentEntity> students;
}
