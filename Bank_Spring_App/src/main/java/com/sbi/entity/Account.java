package com.sbi.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Entity
@Data
public class Account {
	
	@Id
	//@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long accountNumber;
	
	@Column(nullable = false)
	private String accountHolderName;

	@Column(nullable = false)
	private double balance;
	

}
