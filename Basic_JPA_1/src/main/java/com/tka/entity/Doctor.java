package com.tka.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Doctor {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String specialized;
	private double salary;

	public Doctor() {
		super();

	}

	public Doctor(int id, String name, String specialized, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.specialized = specialized;
		this.salary = salary;
	}

	public Doctor(String name, String specialized, double salary) {
		super();
		this.name = name;
		this.specialized = specialized;
		this.salary = salary;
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

	public String getSpecialized() {
		return specialized;
	}

	public void setSpecialized(String specialized) {
		this.specialized = specialized;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Doctor [id=" + id + ", name=" + name + ", specialized=" + specialized + ", salary=" + salary + "]";
	}

}
