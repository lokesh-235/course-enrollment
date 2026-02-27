package com.example.coursesEnrollment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class CoursesEnrollmentApplication {

	public static void main(String[] args) {
		SpringApplication.run(CoursesEnrollmentApplication.class, args);
	}

}
