package com.aditya.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.aditya.repo.Payment;

@Service
public class PaymentService {
	
	@Autowired
	@Qualifier("phonePay")
	private Payment p;
	
	public String pay() {
		
		return p.pay();
	}

}
