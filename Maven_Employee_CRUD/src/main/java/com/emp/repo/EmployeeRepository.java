package com.emp.repo;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.emp.entity.Employee;

public class EmployeeRepository {

	private static SessionFactory config() {

		SessionFactory sf = new Configuration().configure().buildSessionFactory();

		return sf;
	}

	public Integer addEmployee(Employee emp) {

		Session s = config().openSession();

		Transaction tr = s.beginTransaction();

		int id = (Integer) s.save(emp);

		tr.commit();

		s.close();

		return id;
	}

	public List<Employee> showAllEmployee() {

		try (Session s = config().openSession()) {

			Criteria cr = s.createCriteria(Employee.class);

			List<Employee> emps = cr.list();

			return emps;
		}

	}

	public int updateEmployeeById(int id, Employee newEmp) {

		Session s = config().openSession();

		Employee exEmp = s.get(Employee.class, id);

		if (exEmp != null) {
			Transaction tr = s.beginTransaction();

			exEmp.setName(newEmp.getName());
			exEmp.setRole(newEmp.getRole());
			exEmp.setSalary(newEmp.getSalary());

			s.update(exEmp);

			tr.commit();
			s.close();

			return exEmp.getId();
		} else {
			return 0;
		}
	}
	
	public int deleteEmployeeById(int id) {

		Session s = config().openSession();

		Employee emp = s.load(Employee.class, id);

		if (emp != null) {

			Transaction tr = s.beginTransaction();

			s.delete(emp);

			tr.commit();
			s.close();

			return id;
		} else {
			return 0;
		}
	}

	
	
	
	
	
	
	

}
