package com.person.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class VotingCard {

	@Id
	private String vid;

	private String constituency;

	@OneToOne(mappedBy = "vcard")
	private Person person;

	public VotingCard() {
		super();
		// TODO Auto-generated constructor stub
	}

	public VotingCard(String vid, String constituency, Person person) {
		super();
		this.vid = vid;
		this.constituency = constituency;
		this.person = person;
	}

	public VotingCard(String vid, String constituency) {
		super();
		this.vid = vid;
		this.constituency = constituency;
	}

	public String getVid() {
		return vid;
	}

	public void setVid(String vid) {
		this.vid = vid;
	}

	public String getConstituency() {
		return constituency;
	}

	public void setConstituency(String constituency) {
		this.constituency = constituency;
	}

	public Person getPerson() {
		return person;
	}

	public void setPerson(Person person) {
		this.person = person;
	}

	@Override
	public String toString() {
		return "VotingCard [vid=" + vid + ", constituency=" + constituency + ", person=" + person + "]";
	}

}
