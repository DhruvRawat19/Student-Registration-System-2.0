package com.example.demo.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.demo.model.Student;

public interface StudentDao {
	public String addStudentDao(Student student);
	public Student searchStudentDao(String rno);
	public String updateStudentDao(Student student);
	public String deleteStudentDao(String rno);
	public List<Student> showallStudentDao();
}
