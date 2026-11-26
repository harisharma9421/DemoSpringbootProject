package com.springboot.student_management_system.Repository;

import com.springboot.student_management_system.DTO.StudentDTOs.StudentResponseDTO;
import com.springboot.student_management_system.Entity.StudentEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
    boolean existsByEmail(String email);

    @EntityGraph(attributePaths = {"address", "departmentEntity", "courses"})
    Optional<StudentEntity> findByEmail(String email);

    @Override
    @EntityGraph(attributePaths = {"address", "departmentEntity", "courses"})
    Optional<StudentEntity> findById(Long id);

    @Override
    @EntityGraph(attributePaths = {"address", "departmentEntity", "courses"})
    List<StudentEntity> findAll();

    @Query("""
            SELECT COUNT(s)
            FROM StudentEntity s
            JOIN s.courses c
            WHERE LOWER(c.courseName) = LOWER(:courseName)
            """)
    Long countStudentByCourse(@Param("courseName") String courseName);
    @Modifying
    @Transactional
    @Query("DELETE FROM StudentEntity s WHERE s.email = :email")
    void deleteByEmail(@Param("email") String email);
    @Query("""
        SELECT s FROM StudentEntity s
        JOIN s.courses c
        WHERE s.studentFirstName = :studentFirstName
        AND LOWER(c.courseName) = LOWER(:course)
        """)
    List<StudentEntity> findByFirstNameAndCourse(
            @Param("studentFirstName") String studentFirstName,
            @Param("course") String course
    );
    List<StudentEntity> findByStudentFirstNameContainingIgnoreCase(String keyword);
}
