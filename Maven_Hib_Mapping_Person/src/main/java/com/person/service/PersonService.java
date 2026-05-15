package com.person.service;

import com.person.entity.Person;
import com.person.repository.PersonRepository;

public class PersonService {
	
	PersonRepository pr = new PersonRepository();
	
	public void addPerson(Person person) {
		
		pr.addPerson(person);
	}
}
