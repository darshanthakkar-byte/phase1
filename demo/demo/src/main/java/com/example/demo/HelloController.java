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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController		//Springboot...this class handles web request -- "I'm a controller! Register my endpoints!"
@RequestMapping("/api/v1")
public class HelloController {

	@Autowired
	private StudentRepository studentRepository;
	@GetMapping("/hello")
	public String sayHello() {
		return "Hello from Springboot!";
	}
	
	@GetMapping("/greet")
	public String greetUser() {
		return "Hello! You are doing great in your internship!";
	}
	
	@GetMapping("/greet/{name}")
	public String greetUser2(@PathVariable String name) {
		return "Hello " + name + " One More API Haan!";
	}
	
	@GetMapping("/greetagain/{name}")
	public String greetUserAgain(@PathVariable("name") String userName) {
		return "Hello " + userName + " Fab Haan!";
	}
	
	@GetMapping("/greet/{name}/{city}")
	public String greetWithCity(@PathVariable String name, @PathVariable String city) {
		return "Hello " + name + " How is weather in " + city + "?";
	}
	
	@GetMapping("/greetagain/{name}/{city}")
	public String greetUserAgain(@PathVariable("name") String userName, @PathVariable("city") String userCity) {
		return "Hello " + userName + " from " + userCity + ".";
	}
	
	@GetMapping("/paragreet")
	public String greetWithParam(@RequestParam String name, @RequestParam String course) {		//By default, @RequestParam is REQUIRED!
		return name + " is in " + course + " Course!";
	}
	
	@GetMapping("/paragreet2")
	public String greetWithParam2(@RequestParam String name, @RequestParam(required = false, defaultValue = "Unknown") String course) {	//if i dont give default value it will say null course, if I just give default value it will make it optional automatically
		return name + " is in " + course + " Course!";
	}
	
	@PostMapping("/register")
	public String registerUser(@RequestBody Students data) {		//@RequestBody = Opening the envelope and reading what's inside...storing in data
		//SB will set data, name key it will set with setName in Students obj and age key's value with setAge...so we retriving n checking if set
		return "Registered : " + data.getName() + ", Age: " + data.getAge();
	}
	//Extra fields in JSON? → Ignored
	//Missing fields in JSON? → Uses default values (0 for int, null for String)
	//Wrong data type? → Then you get an error!
	
	
	//The Matching Rule:
		//JSON Key: "name"
		//Spring Boot looks for: setName() method
		//Removes "set" and lowercases first letter: name
		//Match! - Calls setName("Rahul")
	
	@PostMapping("/reg")
	public String register(@RequestBody Students data) {
		studentRepository.save(data);
		return "Registered with ID : " + data.getId();
	}
	
	@GetMapping("/students")
	public List<Students> retriveStudents(){
		return studentRepository.findAll();
	}
	@GetMapping("/students/{id}")
	public Students findStudentWithId(@PathVariable Long id){
		return studentRepository.findById(id).orElse(null);
	}
	@PutMapping("/students/{id}")
	public String updateStudent(@PathVariable Long id, @RequestBody Students updateStudentObj) {
		Students existingStudent = studentRepository.findById(id).orElse(null); //here storing after finding as if exists needs to be updated later as well
		if(existingStudent == null)
			return "Student Not Found";
		if(updateStudentObj.getName()!=null)
			existingStudent.setName(updateStudentObj.getName());
		if(updateStudentObj.getAge()!=0)
			existingStudent.setAge(updateStudentObj.getAge());
		studentRepository.save(existingStudent);
		return "Success";
	}
	
	@DeleteMapping("/students/{id}")
	public String deleteStudent(@PathVariable Long id) {
		if(studentRepository.existsById(id)) {	//here we just need to check if exists so no need to store in any variable directly use method to check exist or not
			studentRepository.deleteById(id);
			return "Successfully Deleted";
		}
		else {
			return "Record Not Found!";
		}
	}
}