package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;

@Controller
public class HomeController {
	@Autowired
	StudentService studentService;
	
	
	@GetMapping("/")
	public String home()
	{
		return "home";
	}
	@GetMapping("/pagename")
	public String pagedemo(@RequestParam("page") String page)
	{
		return page;
	}
	
	@GetMapping("/insert")
	public String insertDemo(@ModelAttribute Student student,Model model)
	{
		if (student.getUrno() != null && !student.getUrno().trim().isEmpty()) {
	        String status = studentService.addStudentService(student);
	        model.addAttribute("msg", status);
	        return "redirect:/showall";
	    }
		return "insert";
	}
	
	@GetMapping("/search")
	public String searchDemo(@RequestParam("urno") String urno,Model model)
	{
		Student student=studentService.searchStudentService(urno);
		if(student!=null)
		{
			model.addAttribute("data",student);
		}
		else
		{
			model.addAttribute("msg","data doesn't exits");
		}
		return "search";
	}
	
	@GetMapping("/update")
	public String updateDemo(@ModelAttribute Student student, @RequestParam(name = "u1", required = false) String u1, Model model) {

	    if (u1 == null) {
	        if (student.getUrno() != null) {
	            String status = studentService.updateStudentService(student);
	            model.addAttribute("status", status);
	            return "redirect:/showall";
	        }
	    } else {
	        Student stu = studentService.searchStudentService(u1);
	        if (stu == null) {
	            model.addAttribute("status", "rno not exist");
	        } else {
	            model.addAttribute("data", stu);
	        }
	    }
	    return "update";
	}
	@GetMapping("/delete")
	public String updateDemo(@RequestParam("urno")String urno, Model model) {

	    Student stu=studentService.searchStudentService(urno);
	    if(stu!=null)
	    {
	    	String status=studentService.deleteStudentService(urno);
	    	model.addAttribute("status", status);
	    	return "redirect:/showall";
	    }
	    else {
	    model.addAttribute("msg","data does not exists");
	    }
	    return "delete";
	}
	
	@GetMapping("/showall")
	public String showAllDemo(Model model) {
	    List<Student> list = studentService.showallStudentService(); // Apni service method ka exact naam check kar lein

	    if (list != null && !list.isEmpty()) {
	        model.addAttribute("list", list);
	    } else {
	        model.addAttribute("msg", "No student records found");
	    }

	    return "showall";
	}
	
	
}
