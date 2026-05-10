package com.example.Student_Management_System.service;

import com.example.Student_Management_System.Entities.student;

public interface StudentService {
	String addStudent(student s);
	Iterable<student>getstudent();
	String deleteById(int stud_id);
}
