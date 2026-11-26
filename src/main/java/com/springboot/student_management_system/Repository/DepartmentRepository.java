package com.springboot.student_management_system.Repository;
import com.springboot.student_management_system.Entity.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Long> {
    Optional<DepartmentEntity> findByDepartmentNameIgnoreCase(String departmentName);
}