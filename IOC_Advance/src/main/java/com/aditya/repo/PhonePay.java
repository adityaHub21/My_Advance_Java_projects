package com.aditya.repo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class PhonePay implements Payment {

	@Override
	@Primary
	public String pay() {
		
		return "Payment done by PhonePay..";
	}

}
