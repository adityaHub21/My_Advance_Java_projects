package com.person.controller;

import com.person.entity.Person;
import com.person.service.PersonService;

public class PersonController {

	PersonService ps = new PersonService();
	
	public void aadPerson(Person person) {

		ps.addPerson(person);
	}

}
