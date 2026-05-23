package com.emp;

import java.util.List;

public class EmployeeService {
	
	EmployeeReposiory er = new EmployeeReposiory();

	public void createDb() throws Exception {

		er.createDb();
	}

	public void createTable() throws Exception {

		er.createTable();
	}

	public int insertEmployee(Employee emp) throws Exception {

		return er.insertEmployee(emp);
	}

	public int insertMultipleEmployees(List<Employee> employees) throws Exception {

		int rows = 0;

		for (Employee emp : employees) {

			rows += insertEmployee(emp);
		}

		return rows;
	}
	
	public void showEmpDetails() throws Exception {
		
		er.showEmpDetails();
		
	}

}
