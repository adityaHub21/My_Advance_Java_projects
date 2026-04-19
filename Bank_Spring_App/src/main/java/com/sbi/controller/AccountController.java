package com.sbi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sbi.entity.Account;
import com.sbi.service.AccountService;

@RestController
@RequestMapping("www.sbi.com")
public class AccountController {

	private AccountService as;

	public AccountController(AccountService as) {

		this.as = as;
	}

	@PostMapping("/open-Account")
	public Account openAcc(@RequestBody Account user) {

		return as.openAcc(user);
	}

	@GetMapping("/Show-All-Users")
	public List<Account> getAllUsers() {

		return as.getAllUsers();
	}

	@PutMapping("/update-detail")
	public Account updateDetail(@RequestBody Account updateUser) {

		return as.updateDetail(updateUser);
	}

	@DeleteMapping("/delete-user-by-id /{id}")
	public String deleteUser(@PathVariable long id) {

		as.deleteUser(id);

		return "Account no : "+id+" ,this account will be deleted...";
	}
}
