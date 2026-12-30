
package com.springboot.student_management_system.Specification;

import com.springboot.student_management_system.Entity.StudentEntity;
import org.springframework.data.jpa.domain.Specification;

public class StudentSpecification {

    public static Specification<StudentEntity> hasStudentFirstName(
            String studentFirstName) {

        return (root, query, criteriaBuilder) -> {

            if (studentFirstName == null || studentFirstName.isBlank()) {
                return null;
            }

            return criteriaBuilder.equal(
                    root.get("studentFirstName"),
                    studentFirstName
            );
        };
    }

    public static Specification<StudentEntity> hasStudentLastName(
            String studentLastName) {

        return (root, query, criteriaBuilder) -> {

            if (studentLastName == null || studentLastName.isBlank()) {
                return null;
            }

            return criteriaBuilder.equal(
                    root.get("studentLastName"),
                    studentLastName
            );
        };
    }

    public static Specification<StudentEntity> hasCourse(String course) {

        return (root, query, criteriaBuilder) -> {

            if (course == null || course.isBlank()) {
                return null;
            }

            return criteriaBuilder.equal(
                    root.get("course"),
                    course
            );
        };
    }

    public static Specification<StudentEntity> hasAddress(String address) {

        return (root, query, criteriaBuilder) -> {

            if (address == null || address.isBlank()) {
                return null;
            }

            return criteriaBuilder.equal(
                    root.get("address"),
                    address
            );
        };
    }

    public static Specification<StudentEntity> hasEmail(String email) {

        return (root, query, criteriaBuilder) -> {

            if (email == null || email.isBlank()) {
                return null;
            }

            return criteriaBuilder.equal(
                    root.get("email"),
                    email
            );
        };
    }
}
