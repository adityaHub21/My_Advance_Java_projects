package com.aditya;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@ComponentScan({"com"})
@EnableAspectJAutoProxy
public class SpringAopApplication {

	public static void main(String[] args) {
		
		ConfigurableApplicationContext run = SpringApplication.run(SpringAopApplication.class, args);
		
		System.out.println(run.getBeanDefinitionCount());
		
		System.err.println("Application Started...");
		
		
	}

}
