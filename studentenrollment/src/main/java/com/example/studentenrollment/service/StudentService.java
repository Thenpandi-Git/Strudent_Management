package com.example.studentenrollment.service;


import com.example.studentenrollment.entity.Student;
import com.example.studentenrollment.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


@Service
public class StudentService {


private final StudentRepository repo;


public StudentService(StudentRepository repo) {
this.repo = repo;
}


public List<Student> getAllStudents() { return repo.findAll(); }
public Optional<Student> getStudentById(Long id) { return repo.findById(id); }
public Student saveStudent(Student s) { return repo.save(s); }


public Student updateStudent(Long id, Student student) {
return repo.findById(id).map(existing -> {
existing.setName(student.getName());
existing.setEmail(student.getEmail());
existing.setCourse(student.getCourse());
existing.setYear(student.getYear());
return repo.save(existing);
}).orElse(null);
}


public void deleteStudent(Long id) { repo.deleteById(id); }
}