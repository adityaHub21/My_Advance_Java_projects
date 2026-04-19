package com.aditya.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aditya.service.EmployeeService;
import com.aditya.service.PaymentService;

@RestController
public class EmployeeController {

	@Autowired
	private EmployeeService es;

	@Autowired
	private PaymentService ps;

	@GetMapping("/Do-pay")
	public String pay() {

		return ps.pay();
	}

	@GetMapping("/hello-Tcs")
	public String helloTcs() {

		return es.helloTcs();
	}

}
