package com.emp;

import java.util.Arrays;
import java.util.List;


import com.emp.controller.EmployeeController;
import com.emp.entity.Employee;

public class Test {
	
	public static void main(String[] args) {
		
		EmployeeController ec = new EmployeeController();
		
		Employee newEmp  = new Employee("Avinash jain", "Manager", 150000);
		
		Employee e1  = new Employee("Neha Patil", "Tester", 53456);
		Employee e2  = new Employee("Aditya jain", "Developer", 80000);
		Employee e3  = new Employee("Sneha Kulkarni", "Developer", 84500);
		Employee e4  = new Employee("Pooja Verma", "Tester", 52000);
		Employee e5  = new Employee("Rahul Mehta", "Manager", 150000);
		Employee e6  = new Employee("Neha Joshi", "Developer", 98000);
		Employee e7  = new Employee("Kunal Deshpande", "Developer", 112000);
		Employee e8  = new Employee("Anjali Rao", "Tester", 88000);
		Employee e9  = new Employee("Vikas Singh", "Manager", 165000);
		Employee e10 = new Employee("Priya Nair", "Tester", 91000);
		Employee e11 = new Employee("Rohit Kulkarni", "Developer", 105000);
		Employee e12 = new Employee("Meena Iyer", "Tester", 72000);
		Employee e13 = new Employee("Suresh Pawar", "Manager", 140000);
		Employee e14 = new Employee("Kavita Joshi", "Developer", 99000);
		Employee e15 = new Employee("Nikhil Patil", "Tester", 68000);
		Employee e16 = new Employee("Aarti Deshmukh", "Developer", 87000);
		Employee e17 = new Employee("Sanjay More", "Manager", 155000);
		Employee e18 = new Employee("Pallavi Shinde", "Tester", 76000);
		Employee e19 = new Employee("Omkar Jadhav", "Developer", 92000);
		Employee e20 = new Employee("Rina Chavan", "Manager", 145000);
		
		List<Employee> emps = Arrays.asList(e1, e2, e3, e4, e5,e6, e7, e8, e9, e10, e11, e12, e13, e14, e15, e16, e17, e18, e19, e20 );
		
		//ec.addAllEmployee(emps);
	   //ec.showAllEmployee();
	  //ec.updateEmployeeById(2, newEmp);
		
		ec.deleteEmployeeById(20);
		 
	}
}
