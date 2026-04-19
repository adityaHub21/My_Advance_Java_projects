package com.aditya.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tcs.EmployeeDemo;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeDemo ed;
	
	public String helloTcs() {
		
		return ed.helloTcs();
	}

}
