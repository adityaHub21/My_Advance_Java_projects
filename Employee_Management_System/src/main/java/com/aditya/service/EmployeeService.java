package com.aditya.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.aditya.entity.Employee;
import com.aditya.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	private EmployeeRepository er;
	
	EmployeeService(EmployeeRepository er){

		this.er = er;
		
	}
	
	  public Employee saveEmployee(Employee emp) {
	        return er.save(emp);
	    }

	   
	    public List<Employee> getAllEmployees() {
	        return er.findAll();
	    }

	    
	    public Employee getEmployeeById(int id) {
	        return er.findById(id)
	                 .orElseThrow(() -> new RuntimeException("Employee not found"));
	    }

	  
	    public Employee updateEmployee(int id, Employee updatedEmp) {
	        Employee emp = er.findById(id)
	                         .orElseThrow(() -> new RuntimeException("Employee not found"));

	        emp.setName(updatedEmp.getName());
	        emp.setSalary(updatedEmp.getSalary());

	        return er.save(emp);
	    }

	 
	    public String deleteEmployee(int id) {
	        er.deleteById(id);
	        return "Employee deleted successfully";
	    }

}
