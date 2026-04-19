package com.aditya;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan({"com" , "abc" , "xyz"})
public class SpringIocApplication {

	public static void main(String[] args) {
		
		ConfigurableApplicationContext context = SpringApplication.run(SpringIocApplication.class, args);
		
		System.err.println("Application Started...!");
		
		System.out.println(context.getBeanDefinitionCount());
	}

}
