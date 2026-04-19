package com.aditya;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import tcs.EmployeeDemo;

@Configuration
public class AppConfig {
	
	@Bean
	public EmployeeDemo employeeDemo(){
		
		return new EmployeeDemo();	
	};

}
