package com.example.studentenrollment.Controller;


import com.example.studentenrollment.entity.Student;
import com.example.studentenrollment.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/students")
@CrossOrigin("*")
public class StudentController {


private final StudentService service;
public StudentController(StudentService service) { this.service = service; }


@GetMapping("/getAll")
public List<Student> getAll() { return service.getAllStudents(); }


@GetMapping("/{id}")
public ResponseEntity<Student> getById(@PathVariable Long id) {
return service.getStudentById(id)
.map(ResponseEntity::ok)
.orElse(ResponseEntity.notFound().build());
}


@PostMapping("/add")
public ResponseEntity<Student> create(@RequestBody Student student) {
Student saved = service.saveStudent(student);
return ResponseEntity.ok(saved);
}


@PutMapping("/{id}")
public ResponseEntity<String> update(@PathVariable Long id, @RequestBody Student student) {
Student updated = service.updateStudent(id, student);
if (updated != null)
	return ResponseEntity.ok("Updated");
	
else
	return ResponseEntity.noContent().build();
}


@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id) {
    service.deleteStudent(id);
    return ResponseEntity.ok("Student deleted successfully");
}

}