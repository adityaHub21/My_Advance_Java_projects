package com.aditya.service;

import org.springframework.stereotype.Service;

import com.aditya.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	private EmployeeRepository er;

	public EmployeeService(EmployeeRepository er) {
		super();
		this.er = er;
	}

	

}
