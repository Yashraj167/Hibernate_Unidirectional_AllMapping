package com.jsp.mobileprocessors;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.jsp.mobileprocessors.entity.Mobile;
import com.jsp.mobileprocessors.entity.Processor;

public class MobileProcDriver {
	
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("amey");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Processor p1=new Processor(920, "Snapdragon ", 292.3, 8, true);
		Mobile m1=new Mobile(101,"Vivo", "T1 5G", 15000, 50, p1);
		
		Processor p2=new Processor(921, "Snapdragon 839 ", 902.3, 12, false);
		Mobile m2=new Mobile(102,"Realme", "XT 5G", 25000, 60, p2);
		
		et.begin();
		
		em.persist(p1);
		em.persist(m1);
		
		em.persist(p2);
		em.persist(m2);
		
		et.commit();
	}

}
