package com.aditya.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aditya.entity.Student;
import com.aditya.service.StudentService;

@RestController
@RequestMapping("www.Aditya-Solutions.com/")
public class StudentController {

	@Autowired
	private StudentService ss;

	@PostMapping("save")
	public Student saveStudetn(@RequestBody Student std) {

		return ss.saveStudent(std);
	}

	@PostMapping("save-all-Student")
	public List<Student> saveAllStudedts(@RequestBody List<Student> allStudedts) {

		return ss.saveAllStudedts(allStudedts);
	}

	@GetMapping("Show-all-Student")
	public List<Student> getAllStudent() {

		return ss.getAllStudent();
	}

	@PutMapping("update-student")
	public Student updateStudentById(@RequestBody Student std) {

		return ss.saveStudent(std);
	}
	
	@DeleteMapping("delete-std-by-id/{id}")
	public String deleteById(@PathVariable int id) {
		
		return ss.deleteBYId(id);
	}
	
	

}
