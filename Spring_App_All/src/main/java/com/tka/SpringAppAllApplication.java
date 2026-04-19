package com.tka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan({"tka","com"})
@EnableJpaRepositories(basePackages = "tka.repo")
public class SpringAppAllApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringAppAllApplication.class, args);
		System.err.println("app started...");
	}

}
