package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dao.StudentDao;
import com.example.demo.model.Student;

@Service
public class StudentServiceImpl implements StudentService {
	@Autowired
	StudentDao studentDao;
	@Override
	public String addStudentService(Student student) {
		// TODO Auto-generated method stub
		String status=studentDao.addStudentDao(student);
		return status;
	}

	@Override
	public Student searchStudentService(String rno) {
		// TODO Auto-generated method stub
		Student student=studentDao.searchStudentDao(rno);
		return student;
	}

	@Override
	public String updateStudentService(Student student) {
		// TODO Auto-generated method stub
		String status=studentDao.updateStudentDao(student);
		return status;
	}

	@Override
	public String deleteStudentService(String rno) {
		// TODO Auto-generated method stub
		String status=studentDao.deleteStudentDao(rno);
		return status;
	}

	@Override
	public List<Student> showallStudentService() {
		// TODO Auto-generated method stub
		List<Student>list=studentDao.showallStudentDao();
		return list;
	}

}
