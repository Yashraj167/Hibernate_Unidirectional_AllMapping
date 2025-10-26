package com.jsp.librarybooks;

import java.util.ArrayList;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.jsp.librarybooks.entity.Books;
import com.jsp.librarybooks.entity.Library;

public class LibraryBooksDriver {
	
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("amey");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Books b1=new Books(101,"Good Vibe. Good Life","Vex king",738.9);
		Books b2=new Books(102,"Wings of Fire","Abdul Kalam",208.9);
		Books b3=new Books(103,"The Entreprenuer","Sharad Tandale",538.9);
		
		ArrayList<Books> list=new ArrayList<>();
		list.add(b1);
		list.add(b2);
		list.add(b3);
		
		Library l1=new Library(01, "H j Library", "pavan sir",list);
		
		et.begin();
		
		em.persist(b1);
		em.persist(b2);
		em.persist(b3);
		
		em.persist(l1);
		
		et.commit();
		
	}

}
