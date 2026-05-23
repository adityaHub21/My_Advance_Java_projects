package com.emp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class EmployeeReposiory {

	public void myConnection() throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

	}

	public void createDb() throws Exception {

		myConnection();

		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/", "root", "aditya");

		PreparedStatement ps = conn.prepareStatement("CREATE DATABASE IF NOT EXISTS Wipro;");

		ps.execute();

		System.out.println("Database created or already exist");
	}

	public void createTable() throws Exception {

		myConnection();

		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Wipro", "root", "aditya");

		PreparedStatement statement = conn
				.prepareStatement("CREATE TABLE IF NOT EXISTS Employee(id int primary key auto_increment , "
						+ "fullname varchar(60) not null , role varchar(40) not null, salary double )");

		statement.execute();

		System.out.println("Table created or already exist..");

	}

	public int insertEmployee(Employee emp) throws Exception {

		myConnection();

		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Wipro", "root", "aditya");

		PreparedStatement ps = conn.prepareStatement("insert into Employee values (?,?,?,?) ");

		ps.setInt(1, emp.getId());
		ps.setString(2, emp.getFullname());
		ps.setString(3, emp.getRole());
		ps.setDouble(4, emp.getSalary());

		int rs = ps.executeUpdate();

		return rs;

	}

	public void showEmpDetails() throws Exception {

		myConnection();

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
