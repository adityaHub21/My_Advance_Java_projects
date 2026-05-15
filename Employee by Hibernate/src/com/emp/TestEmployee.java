package com.emp;

public class TestEmployee {
	
	public static void main(String[] args) throws Exception {
		
		EmployeeReposiory er = new EmployeeReposiory();
		
		Employee e1 = new Employee(101, "Raj patil", "Dev", 123456);
		
		er.insertEmployee(e1);
		
	}

}
