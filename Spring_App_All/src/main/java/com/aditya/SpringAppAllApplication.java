package com.aditya;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringAppAllApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(SpringAppAllApplication.class, args);
		System.out.println(run.getBeanDefinitionCount());
		
		System.err.println("Application Started...");
		
	}

}
