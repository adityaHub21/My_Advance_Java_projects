package com.aditya.employee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository er;

	public Employee saveEmployee(Employee emp) {
	
		return er.save(emp);
	}

	public List<Employee> showEmployees() {
		
		return er.findAll();
	}

	public Employee updateEmployee(Employee newEmp) {
		
		return er.save(newEmp);
	}

	public String deleteEmployee(int id) {
		
		er.deleteById(id);
		
		return "Employee with ID " + id + " deleted successfully";
	}
	
	

}
