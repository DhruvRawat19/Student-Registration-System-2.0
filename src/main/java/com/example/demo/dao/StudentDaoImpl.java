package com.example.demo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Student;
@Repository
public class StudentDaoImpl implements StudentDao {

	@Autowired
	JdbcTemplate jdbcTemplate;
	@Override
	public String addStudentDao(Student student) {
		// TODO Auto-generated method stub
		String status="";
		String query="insert into insmarks values(?,?,?,?,?)";
		Object[] data= {student.getUrno(),student.getUname(),student.getUphy(),student.getUche(),student.getUmaths()};
		int x=jdbcTemplate.update(query,data);
		if(x>0)
		{
			status="data inserted";
		}
		else
		{
			status="data not inserted";
		}
		return status;
	}

	@Override
	public Student searchStudentDao(String rno) {
		// TODO Auto-generated method stub
		
		String query="select * from insmarks where urno=?";
		
		List<Student>list=jdbcTemplate.query(query,(rs,i)->{
		Student stu=new Student();
		stu.setUrno(rs.getString(1));
		stu.setUname(rs.getString(2));
		stu.setUphy(rs.getString(3));
		stu.setUche(rs.getString(4));
		stu.setUmaths(rs.getString(5));
		return stu;
		},rno);
		Student student=null;
		if(!list.isEmpty())
		{
			student=list.get(0);
		}
		return student;
	}

	@Override
	public String updateStudentDao(Student student) {
		// TODO Auto-generated method stub
		String status="";
		String query="update insmarks set uname=?,uphy=?,uche=?,umaths=? where urno=?";
		Object[] data= {student.getUname(),student.getUphy(),student.getUche(),student.getUmaths(),student.getUrno()};
		int x=jdbcTemplate.update(query,data);
		if(x>0)
		{
			status="data updated";
		}
		else
		{
			status="data not updated";
		}
		return status;
	}

	@Override
	public String deleteStudentDao(String rno) {
		// TODO Auto-generated method stub
		String status="";
		String query="delete from insmarks where urno=?";
		int x=jdbcTemplate.update(query,rno);
		if(x>0)status="data deleted";
		else status="data not deleted";
		return status;
	}

	@Override
	public List<Student> showallStudentDao() {
	    String query= "Select * from insmarks";

	    List<Student> list = jdbcTemplate.query(query, (rs,i) -> {
	        Student stu = new Student();
	        stu.setUrno(rs.getString("urno"));
	        stu.setUname(rs.getString("uname"));
	        stu.setUphy(rs.getString("uphy"));
	        stu.setUche(rs.getString("uche"));
	        stu.setUmaths(rs.getString("umaths"));
	        return stu;
	    });

	    return list;
	}

}
