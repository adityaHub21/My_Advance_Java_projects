package com.sbi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sbi.entity.Account;
import com.sbi.repository.AccountRepository;

@Service
public class AccountService {

	private AccountRepository ar;

	public AccountService(AccountRepository ar) {

		this.ar = ar;
	}

	public Account openAcc(Account user) {

		return ar.save(user);
	}

	public List<Account> getAllUsers() {

		return ar.findAll();
	}

	public Account updateDetail(Account updateUser) {

		return ar.save(updateUser);
	}

	public String deleteUser(long id) {

		ar.deleteById(id);

		return "Account no : "+id+" ,this account will be deleted...";
	}

}
