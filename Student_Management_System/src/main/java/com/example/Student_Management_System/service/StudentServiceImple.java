package com.example.Student_Management_System.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Student_Management_System.Entities.student;
import com.example.Student_Management_System.Repositories.studentRepository;

@Service
public class StudentServiceImple implements StudentService {
	@Autowired
	studentRepository obj;
	
	public String addStudent(student s) {
		
		
		obj.save(s);
		return "Student data addes sucessfully";
		
	}
	
	public Iterable<student> getstudent(){
		return obj.findAll();
		
	}
	
	public String deleteById(int stud_id) {
		obj.deleteById(stud_id);
		
		return "Record deleted successfully";
	}
	

}
