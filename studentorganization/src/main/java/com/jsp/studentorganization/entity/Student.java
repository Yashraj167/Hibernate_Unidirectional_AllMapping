package com.jsp.studentorganization.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Student {
	
	@Id
	int id;
	String name;
	int sclass;
	String address;
	double percentage;
	@ManyToOne
	Organization org;
	
	public Student() {
		// TODO Auto-generated constructor stub
	}

	public Student(int id, String name, int sclass, String address, double percentage, Organization org) {
		super();
		this.id = id;
		this.name = name;
		this.sclass = sclass;
		this.address = address;
		this.percentage = percentage;
		this.org = org;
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

	public int getSclass() {
		return sclass;
	}

	public void setSclass(int sclass) {
		this.sclass = sclass;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public double getPercentage() {
		return percentage;
	}

	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}

	public Organization getOrg() {
		return org;
	}

	public void setOrg(Organization org) {
		this.org = org;
	}
	
	
	

}
