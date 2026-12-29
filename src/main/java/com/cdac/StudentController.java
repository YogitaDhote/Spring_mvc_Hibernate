package com.cdac;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudentController {

	@Autowired
	StudentDao dao;
	int result;
	
	@GetMapping("/login")
	public String login() {
		return "login";
	}
	
	@PostMapping("/login")
	public String postLogin(
			@RequestParam ("username") String name,
			@RequestParam ("password") String password,
			Model model
			) {
		if("TopG".equals(name) && "topG@123".equals(password)) {
			model.addAttribute("name",name);
			return "register";
		}
		return "login";
	}
	
	// Display Registration
	@GetMapping("/register")
	public String register() {
		return "register";
	}
	
	// Submit 
	
	@PostMapping("/saveStudent")
	public String saveStudent(
			@RequestParam ("name") String name,
			@RequestParam ("email") String email,
			@RequestParam ("course") String course,
			@RequestParam ("gender") String gender,
			Model model
			) {
		Student s = new Student(name, email, course, gender);
		result = dao.registerStudent(s);
		if(result>0) {
			model.addAttribute("message","Student Registration Successfull");
		}else {
			model.addAttribute("message","Registration Failed ! ");
		}
		return "success";
	}
	
	//View All Studnet
	@GetMapping("/viewStudents")
	public String viewStudent(Model model) {

	    List<Student> students = dao.getAllStudents();

	    model.addAttribute("students", students);

	    return "viewStudents";
	}
	
	// get Student for edit 
	@GetMapping("/editStudent")
	public String editStudent(
			@RequestParam ("sid") int id,
			Model model
			) {
		Student s = dao.getStudent(id);
		model.addAttribute("student",s);
		return "editStudent";
	}
	
	// Update Student
	@PostMapping("/update")
	public String update(
	        @RequestParam("id") int id,
	        @RequestParam("name") String name,
	        @RequestParam("email") String email,
	        @RequestParam("course") String course,
	        @RequestParam("gender") String gender) {

	    Student student = new Student(id, name, email, course, gender);

	    result = dao.updateStudnet(student);

	    return "redirect:/viewStudents";
	}
	
	// delete
	@PostMapping("/delete")
	public String deleteStudent(
			@RequestParam ("id") int id
			) {
		result = dao.deleteStudent(id);
		return "redirect:/viewStudents";
	}
}







