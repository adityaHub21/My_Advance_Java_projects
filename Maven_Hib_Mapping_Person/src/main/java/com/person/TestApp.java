package com.person;

import java.util.Arrays;
import java.util.List;

import com.person.controller.PersonController;
import com.person.entity.Address;
import com.person.entity.Person;
import com.person.entity.VotingCard;

public class TestApp {
	
	public static void main(String[] args) {
		
		PersonController pc = new PersonController();
		
		Address kpune =  new Address(411052 , "Karve Pune") ;
		
		VotingCard tms = new  VotingCard("AVJ1234", "Kothrud - Pune ");
		VotingCard RNM = new  VotingCard("RNM0705", "Kothrud - Pune ");
		VotingCard PHU = new  VotingCard("PHU2701", "Kothrud - Pune ");
		
		Person p1 = new Person(1234 , "Aditya Jain", tms , kpune);
		Person p2 = new Person(4567 , "Rishabh Jain", RNM , kpune);
		Person p3 = new Person(5678 , "Pihu Jain", PHU , kpune);
		
		List<Person> allPerson = Arrays.asList(p1,p2,p3);
		
		kpune.setPersons(allPerson);
		
		pc.aadPerson(p1);
		pc.aadPerson(p2);
		pc.aadPerson(p3);
		
		System.out.println("hello world..");
		
	}

}
