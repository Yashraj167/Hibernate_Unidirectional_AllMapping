package com.jsp.studentorganization.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Organization {

	@Id
	int id;
	String name;
	String work;
	String headOfOrg;
	
	public Organization() {
		// TODO Auto-generated constructor stub
	}

	public Organization(int id, String name, String work, String headOfOrg) {
		super();
		this.id = id;
		this.name = name;
		this.work = work;
		this.headOfOrg = headOfOrg;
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

	public String getWork() {
		return work;
	}

	public void setWork(String work) {
		this.work = work;
	}

	public String getHeadOfOrg() {
		return headOfOrg;
	}

	public void setHeadOfOrg(String headOfOrg) {
		this.headOfOrg = headOfOrg;
	}
	
	
}
