package com.aditya.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aditya.dto.LoginRequestDTO;
import com.aditya.dto.SignupRequestDTO;
import com.aditya.entity.User;
import com.aditya.service.UserService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/aditya")
public class UserController {
	
	private UserService us;
	
	public UserController(UserService us){
		
		this.us = us ;
	}
	
	@PostMapping("/register")
	public User saveUser(@RequestBody SignupRequestDTO user) {
		
		return us.saveUser(user);	
	}
	
	@PostMapping("/login")
    public String loginUser(@RequestBody LoginRequestDTO dto) {

        return us.loginUser(dto.getEmail(), dto.getPassword());
    }
	
	@GetMapping("/users")
	public List<User> getAllUsers() {
	    return us.getAllUsers();
	}

}
