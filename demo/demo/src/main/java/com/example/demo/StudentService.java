package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
	
	@Autowired
    private StudentRepository studentRepository;
	
	public Students saveStudent(Students student) {
		return studentRepository.save(student);
	}
	
	public List<Students> findAllStudents() {
		return studentRepository.findAll();
	}
	public Students findStudent(Long id) {
		return studentRepository.findById(id).orElse(null);
	}
	    
	public Students updateStudent(Long id, Students updateStudentObj) {
		Students existingStudent = studentRepository.findById(id).orElse(null);
		if(existingStudent == null) {
			return null;
		}else {
			if(updateStudentObj.getName()!=null)
				existingStudent.setName(updateStudentObj.getName());
			if(updateStudentObj.getAge()!=0)
				existingStudent.setAge(updateStudentObj.getAge());
		}
			return studentRepository.save(existingStudent);
	}
	public boolean deleteStudent(Long id) {
		Students deleteStudent = studentRepository.findById(id).orElse(null);
		if (deleteStudent != null) {
			studentRepository.delete(deleteStudent); //we can also do existby id then deletebyid
			return true;
		}else {
			return false;
		}
	}
}
