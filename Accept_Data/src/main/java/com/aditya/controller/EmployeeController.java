package com.aditya.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	
	@GetMapping("/first")
	public String hello() {
		return "Hello guys this is my Rest API... ";
	}
	
	@GetMapping("/enter-name/{name}")
	public String enterName(@PathVariable String name){
		
		System.out.println("Console name --> "+name);
		
		return "Wellcome.."+name;	
	}
	
	@GetMapping("/user-sum/{no1}/{no2}")
	public String userAddition(@PathVariable int no1 ,@PathVariable int no2) {
		
		int sum = no1 + no2;
		
		return "Sum = "+ sum;	
	}
	
	@GetMapping("/show")
	public Employee showEmployee() {
		
		Employee emp =  new Employee(101, "Aditya Jain", 50000);
		
		System.out.println(emp);
		return emp;	
	}
	
	@PostMapping("/add")
	public Employee acceptMapping(@RequestBody Employee emp) {
		
		System.out.println("Employee info --> "+emp);
		
		return emp;	
	}

}
