package com.aditya.repo;

import org.springframework.stereotype.Component;

@Component
public class Gpay implements Payment {

	@Override
	public String pay() {
		
		return "Payment done by Gpay..";
	}
		
}
