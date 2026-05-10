package com.example.Student_Management_System.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Student_Management_System.Entities.student;
import com.example.Student_Management_System.service.StudentServiceImple;

@RestController
public class StudentControllers {
	@Autowired
	StudentServiceImple obj;
	
	@PostMapping("/student/addstudent")
	public String addStudent(@RequestBody student s) {
		
		return obj.addStudent(s);
		
		
	}
	
	@GetMapping("student/getstudent")
	public Iterable<student> getstudent(){
		return obj.getstudent();
	}
	
	@DeleteMapping("student/deleteById/{id}")
	public String deleteById(@PathVariable int id) {
		return obj.deleteById(id);
	}
	
 
}
