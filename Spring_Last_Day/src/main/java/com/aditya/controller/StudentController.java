package com.aditya.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.aditya.entity.Students;
import com.aditya.service.StudentService;

@Controller
public class StudentController {
	
	private StudentService ss;

	public StudentController(StudentService ss) {
		
		this.ss = ss;
	}
	
	@GetMapping("/homepage")
	public String homeJaa() {
		
		System.out.println("Home pe aa gaya bhai aage bol kya krna he..");
		
		return "homepage";
	}
	
	@PostMapping("/save-student")
	public String saveStudent(@ModelAttribute Students student) {
		
		Students std = ss.addStudent(student);
		
		return "login";		
	}
	

}
