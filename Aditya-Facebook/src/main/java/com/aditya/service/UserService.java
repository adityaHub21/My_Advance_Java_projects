package com.aditya.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.aditya.dto.SignupRequestDTO;
import com.aditya.entity.User;
import com.aditya.repository.UserRepository;

@Service
public class UserService {
	
	private UserRepository ur ;
	
	public UserService(UserRepository ur){
		
		this.ur = ur ;
		
	}

//	public User saveUser(User u) {
//		
//		return ur.save(u);
//	}
	
	public User saveUser(SignupRequestDTO dto) {

	    User user = new User();

	    user.setName(dto.getName());
	    user.setEmail(dto.getEmail());
	    user.setPassword(dto.getPassword());

	    return ur.save(user);
	}
	
	 public String loginUser(String email, String password) {

	        User user = ur.findByEmail(email);

	        if (user == null) {
	            return "User not found";
	        }

	        if (user.getPassword().equals(password)) {
	            return "Login successful";
	        } else {
	            return "Invalid password";
	        }
	    }
	 
	 public List<User> getAllUsers() {
		    return ur.findAll();
		}

	

}
