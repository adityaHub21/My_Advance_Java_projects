package com.person.entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Address {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id ;
	
	private int pincode;
	
	private String city;
	
	@OneToMany(mappedBy = "address")
	private List<Person> persons ;

	public Address() {
		super();
		
	}

	public Address(int id, int pincode, String city, List<Person> persons) {
		super();
		this.id = id;
		this.pincode = pincode;
		this.city = city;
		this.persons = persons;
	}

	public Address( int pincode, String city) {
		super();
		this.pincode = pincode;
		this.city = city;
	}
		
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getPincode() {
		return pincode;
	}

	public void setPincode(int pincode) {
		this.pincode = pincode;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public List<Person> getPersons() {
		return persons;
	}

	public void setPersons(List<Person> persons) {
		this.persons = persons;
	}

	@Override
	public String toString() {
		return "Address [id=" + id + ", pincode=" + pincode + ", city=" + city + ", persons=" + persons + "]";
	}

	
	
	
	

}
