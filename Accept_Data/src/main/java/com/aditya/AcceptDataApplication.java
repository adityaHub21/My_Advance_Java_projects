package com.aditya;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AcceptDataApplication {

	public static void main(String[] args) {
		SpringApplication.run(AcceptDataApplication.class, args);
		
		System.err.println("App Started...");
	}

}
