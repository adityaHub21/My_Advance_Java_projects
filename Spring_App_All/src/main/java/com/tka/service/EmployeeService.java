package com.tka.service;

import org.springframework.stereotype.Service;

import com.tka.entity.Employee;

import tka.repo.EmployeeRepository;
import tka.repo.EmployeeRepositoryJPA;

@Service
public class EmployeeService {

	private EmployeeRepository empRepo;

	//private EmployeeRepositoryJPA empRepoJPA;

	public EmployeeService(EmployeeRepository empRepo, EmployeeRepositoryJPA empRepoJPA) {
		super();
		this.empRepo = empRepo;
		//this.empRepoJPA = empRepoJPA;
	}

	public Employee saveEmployee(Employee employee) {
		
		return empRepo.save(employee);

	}

}
