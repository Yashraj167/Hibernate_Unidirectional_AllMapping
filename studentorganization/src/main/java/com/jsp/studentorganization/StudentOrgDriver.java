package com.jsp.studentorganization;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.jsp.studentorganization.entity.Organization;
import com.jsp.studentorganization.entity.Student;

public class StudentOrgDriver {
	
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("amey");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Organization org1=new Organization(101,"Nova club","cleaning","Hemant chaudhari");
		
		Student s1=new Student(201,"vedant",9,"pune",67.89,org1);
		Student s2=new Student(202,"vivek",10,"pune",90.12,org1);
		Student s3=new Student(203,"dinesh",8,"mumbai",89.39,org1);
		et.begin();
		
		em.persist(s1);
		em.persist(s2);
		em.persist(s3);
		
		em.persist(org1);
		
		
		et.commit();
	}

}
