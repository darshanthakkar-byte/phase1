package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v2")
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@PostMapping("/students")
	public String createStudent(@RequestBody Students student) {
		Students saved = studentService.saveStudent(student);
		return "Student saved with ID : " + saved.getId();
	}
	@GetMapping("/students")
	public List<Students> fetchAllStudents(){
		return studentService.findAllStudents();
	}
	@GetMapping("/students/{id}")
	public Students fetchStudent(@PathVariable Long id) {
		return studentService.findStudent(id);
	}
	
	@PutMapping("/students/{id}")
	public String updateStudent(@PathVariable Long id, @RequestBody Students student) {
		Students saved = studentService.updateStudent(id, student);
		if (saved != null) {
			return "Student updated successfully!";
		}else {
			return "Student not found!";
		}
	}
	@DeleteMapping("/students/{id}")
	public String deleteStudent(@PathVariable Long id) {
		boolean isDeleted = studentService.deleteStudent(id);
		if (isDeleted)
			return "Deleted";
		
		return "Record Not Found!";
	}
}
