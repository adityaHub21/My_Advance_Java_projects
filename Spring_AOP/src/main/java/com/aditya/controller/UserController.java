package com.aditya.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.aditya.entity.User;
import com.aditya.service.UserService;

@RestController
public class UserController {
	
	private UserService us;

	public UserController(UserService us) {
		
		this.us = us;
	}
	
	@PostMapping("/save-user")
	public User saveUser(@RequestBody User user) {
		
		return us.saveUser(user);
	}
	

}
