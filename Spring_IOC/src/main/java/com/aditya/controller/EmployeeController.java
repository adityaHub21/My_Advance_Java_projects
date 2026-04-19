package com.aditya.controller;

import org.springframework.web.bind.annotation.RestController;

import com.aditya.service.EmployeeService;

@RestController
public class EmployeeController {
	
	private EmployeeService es;

	public EmployeeController(EmployeeService es) {
		super();
		this.es = es;
	}
	
	
	
	

}
