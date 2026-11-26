package com.springboot.student_management_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentManagementSystemApplication {

	public static void main(String[] args) {
		int APP_PORT = 8080;
		SpringApplication.run(StudentManagementSystemApplication.class, args);
		System.out.println("Application running on PORT: "+APP_PORT);
	}
}
