package com.aditya;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class IocAdvanceApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(IocAdvanceApplication.class, args);
		
		System.err.println("Application Started...");
		
		System.out.println(context.getBeanDefinitionCount());
	}

}
