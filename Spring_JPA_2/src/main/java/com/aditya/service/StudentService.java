package com.aditya.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aditya.entity.Student;
import com.aditya.repository.StudentRepository;



@Service public class StudentService {
	
	@Autowired
	private StudentRepository sr;

	public Student saveStudent(Student std) {

		return sr.save(std);
	}
	
	public List<Student> saveAllStudedts (List<Student> allStudedts){
		
		return sr.saveAll(allStudedts);		
	}
	
	public List<Student> getAllStudent() {
		
		return sr.findAll();
	}
	
	public Student updateStudentById(Student std) {
		
		return sr.save(std);	
	}

	public String deleteBYId(int id) {
		
		sr.deleteById(id);
		
		return  "Student with id "+id+" Deleted Successfully.. ";
	}

}
