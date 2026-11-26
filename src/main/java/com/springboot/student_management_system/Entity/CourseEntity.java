package com.springboot.student_management_system.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "courses")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class CourseEntity {
    @Id()
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long courseId;

    @Column(nullable = false)
    private String courseName;
    private String duration;
    private double fees;
    private String instructorName;
    @ManyToMany(mappedBy = "courses")
    private List<StudentEntity> students = new ArrayList<>();
}
