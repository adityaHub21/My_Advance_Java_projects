package com.aditya.First.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RideController {
	
	@RequestMapping("first")
	public String hello(){
		
		return "Hello friends..This is my first API..I am so happy ... I became a successful Developer...";	
	}
	
	@RequestMapping("www.uber.com/bookCab")
	public String bookCab(){
		
		return "Cab booked .. The cab is on the way near to you..";		
	}
}
