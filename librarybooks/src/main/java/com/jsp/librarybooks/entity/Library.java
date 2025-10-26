package com.jsp.librarybooks.entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Library {

	@Id
	int id;
	String name;
	String Librarian;
	@OneToMany
	List<Books> list;
	
	public Library() {
		// TODO Auto-generated constructor stub
	}

	public Library(int id, String name, String librarian, List<Books> list) {
		super();
		this.id = id;
		this.name = name;
		Librarian = librarian;
		this.list = list;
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

	public String getLibrarian() {
		return Librarian;
	}

	public void setLibrarian(String librarian) {
		Librarian = librarian;
	}

	public List<Books> getList() {
		return list;
	}

	public void setList(List<Books> list) {
		this.list = list;
	}
	
	
}
