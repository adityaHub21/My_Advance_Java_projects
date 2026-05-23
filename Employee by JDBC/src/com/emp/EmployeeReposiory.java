package com.emp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class EmployeeReposiory {

	public void insertEmployee(Employee emp) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Wipro", "root", "aditya");

		PreparedStatement ps = conn.prepareStatement("insert into Employee values (?,?,?,?) ");

		ps.setInt(1, emp.getId());
		ps.setString(2, emp.getFullname());
		ps.setString(3, emp.getRole());
		ps.setDouble(4, emp.getSalary());

		int rs = ps.executeUpdate();
		
		if (rs > 0) {
			System.out.println("Employee inserted successfully..");
		} else {
			System.out.println("Employee not inserted..");
		}	
	}

	public void showEmpDetails() throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Wipro", "root", "aditya");

		Statement statement = conn.createStatement();

		ResultSet rs = statement.executeQuery("select * from Employee");

		// ResultSet rs2 = statement.executeQuery("select count(*) from employee ");
		// ResultSet rs = statement.executeQuery("select * from employee order by salary asc");
		// ResultSet rs = statement.executeQuery("select * from employee order by salary desc");

		while (rs.next()) {

			System.out.println(rs.getInt(1) + "   " + rs.getString(2) + "   " + rs.getString(3) + "  " + rs.getDouble(4));
		}

	}

}
