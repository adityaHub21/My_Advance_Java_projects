package com.emp;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmployeeReposiory {

	public void insertEmployee(Employee emp) throws Exception {

		Configuration cfg = new Configuration(); // to configure our java to database

		cfg.configure(); // () default XML File --> hibernate.cfg.xml // We can also pass another name but e need to change the Xml file name .

		cfg.addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();

		Session s = sf.openSession();

		Transaction tr = s.beginTransaction();

		s.save(emp);
		
		tr.commit();
		s.close();

	}

	public void showEmpDetails() throws Exception {

	}

}
