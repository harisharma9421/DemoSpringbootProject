package com.springboot.student_management_system.Repository;

import com.springboot.student_management_system.Entity.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<CourseEntity, Long> {
}
