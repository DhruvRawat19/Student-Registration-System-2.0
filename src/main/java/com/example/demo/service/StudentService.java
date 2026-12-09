package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Student;

public interface StudentService {
	public String addStudentService(Student student);
	public Student searchStudentService(String rno);
	public String updateStudentService(Student student);
	public String deleteStudentService(String rno);
	public List<Student> showallStudentService();
}
