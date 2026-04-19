package com.aditya.service;

import org.springframework.stereotype.Service;

import com.aditya.entity.Students;
import com.aditya.repository.StudentRepository;

@Service
public class StudentService {
	
	private StudentRepository sr;
	
	public StudentService(StudentRepository sr) {
		
		this.sr = sr;
	}
	
	public Students addStudent(Students std) {
		
		return sr.save(std);
	}
	

}
