package com.person.entity;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

@Entity
public class Person {

	@Id
	private int id;

	private String name;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "votingId" , unique = true )
	private VotingCard vcard;

	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "addId")
	private Address address;
	
	

	public Person() {
		super();

	}

	public Person(int id, String name, VotingCard vcard, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.vcard = vcard;
		this.address = address;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public VotingCard getVcard() {
		return vcard;
	}

	public void setVcard(VotingCard vcard) {
		this.vcard = vcard;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Person [id=" + id + ", name=" + name + ", vcard=" + vcard + ", address=" + address + "]";
	};
	
		


}
