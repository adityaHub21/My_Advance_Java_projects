package com.aditya;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class BasicJpa3Application {

	public static void main(String[] args) {
		
		ConfigurableApplicationContext context = SpringApplication.run(BasicJpa3Application.class, args);
		
		System.out.println(context.getBeanDefinitionCount());
		
		System.err.println("Application Started...");
	}

}
