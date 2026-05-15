package com.hibernate_util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
	
	private static final SessionFactory sf ;
	
	static {
		
		try {
			
			sf = new Configuration().configure().buildSessionFactory();
			
		} catch (Exception e) {
			throw new ExceptionInInitializerError(e);
		}
		
	}
	
	public static SessionFactory getSessionFactory () {
		
		return sf;
	}
	

}
