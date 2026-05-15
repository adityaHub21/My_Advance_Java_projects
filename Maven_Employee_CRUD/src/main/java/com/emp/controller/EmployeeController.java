package com.emp.controller;

import java.util.List;

import com.emp.entity.Employee;
import com.emp.service.EmployeeService;

public class EmployeeController {

	EmployeeService es = new EmployeeService();

	public Integer addEmployee(Employee emp) {

		int id = es.addEmployee(emp);

		if (id > 0) {
			System.out.println("employee added successfully..");
		} else {
			System.out.println("employee not added..");

		}

		return id;
	}

	public int addAllEmployee(List<Employee> emps) {

		int rows = es.addAllEmployee(emps);

		if (rows > 0) {
			System.out.println(rows + " Employee added successfully..");
		} else {
			System.out.println("Employee not added..");

		}

		return rows;

	}

	public List<Employee> showAllEmployee() {

		System.out.println("******* All Employees *******");

		for (Employee emps : es.showAllEmployee()) {

			System.out.println(emps);
		}
		return es.showAllEmployee();

	}

	public int updateEmployeeById(int id, Employee newEmp) {

		int rows = es.updateEmployeeById(id, newEmp);

		if (rows > 0) {
			System.out.println(id + " --> updated successfully...");
		} else {
			System.out.println(id + " --> no employee exists...");

		}

		return rows;
	}
	
	public void deleteEmployeeById(int id) {

		int row = es.deleteEmployeeById(id);

		if (row > 0) {
			System.out.println(id + " --> deleted successfully...");
		} else {
			System.out.println(id + " --> no employee exists...");
		}

	}

}
