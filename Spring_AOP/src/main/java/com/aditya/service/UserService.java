package com.aditya.service;

import org.springframework.stereotype.Service;

import com.aditya.entity.User;
import com.aditya.repository.UserRepository;

@Service
public class UserService {
	
	private UserRepository ur;

	public UserService(UserRepository ur) {

		this.ur = ur;
	}
	
	public User saveUser(User user) {
		
		if (user.getAge() > 0 && user.getAge() <=110) {
			
			return ur.save(user);
		} 
		else {
			System.out.println("Please peovide correct age ..");
		}		
		
		return null;
	}
	
	

}
