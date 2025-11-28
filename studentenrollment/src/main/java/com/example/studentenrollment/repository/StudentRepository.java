package com.example.studentenrollment.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.studentenrollment.entity.Student;


public interface StudentRepository extends JpaRepository<Student, Long> {
	
	
}