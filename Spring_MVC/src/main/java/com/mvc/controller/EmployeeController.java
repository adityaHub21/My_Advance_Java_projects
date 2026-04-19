package com.mvc.controller;

import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.stereotype.Controller
public class EmployeeController {
	
	@GetMapping("/home")
	public String home() {
		
		System.out.println("Chal bhai teri to line set ho gayi..");
		
		return "homepage";
	}

}
