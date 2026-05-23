package com.emp.service;

import java.util.List;

import com.emp.entity.Employee;
import com.emp.repo.EmployeeRepository;

public class EmployeeService {
	
	
	EmployeeRepository er = new EmployeeRepository();

	public Integer addEmployee(Employee emp) {

		return er.addEmployee(emp);
	}

	public int addAllEmployee(List<Employee> emp) {
		
		int count = 0 ;
		
		for (Employee emps : emp) {
			
			er.addEmployee(emps);
			
			count++ ;
		}
		
		return count;
	}
	
	public List<Employee> showAllEmployee() { 

		return er.showAllEmployee();
	}
	
	public int updateEmployeeById(int id, Employee newEmp) {
		
		return er.updateEmployeeById(id, newEmp);
	}
	
	public int deleteEmployeeById(int id) {
		
		return er.deleteEmployeeById(id);
	}

}
