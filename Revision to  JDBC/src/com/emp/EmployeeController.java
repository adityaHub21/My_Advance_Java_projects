package com.emp;

import java.util.List;

public class EmployeeController {
	
	EmployeeService es = new EmployeeService();

	public void createDb() throws Exception {

		es.createDb();
	}

	public void createTable() throws Exception {

		es.createTable();
	}

	public void insertEmployee(Employee emp) throws Exception {

		int rows = es.insertEmployee(emp);
		

		if (rows > 0) {
			System.out.println("employee inserted successfully...");
		} else {
			System.out.println("failed to insert employee...");

		}
	}
	
	public void insertMultipleEmployees(List<Employee> employees) throws Exception {

		int rows = es.insertMultipleEmployees(employees);
		
		if (rows > 0) {
			System.out.println(rows+" employees inserted successfully...");
		} else {
			System.out.println("failed to insert employees...");

		}
	}
	
	public void showEmpDetails() throws Exception {
		
		es.showEmpDetails();
	}


}
