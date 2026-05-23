package com.aditya.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RideController {
	
	@GetMapping("/first")
	public String hello() {
		
		return "Hello! My first Spring Boot page..";
	}

}
