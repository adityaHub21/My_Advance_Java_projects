package com.person.repository;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate_util.HibernateUtil;
import com.person.entity.Person;

public class PersonRepository {
	
	public void addPerson(Person person) {
		
		Session s = HibernateUtil.getSessionFactory().openSession();
		
		Transaction tr = s.beginTransaction();
		
		s.save(person);
		
		tr.commit();
		s.close();
	}

}
