package com.gl.project;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class Test {
	public static void main(String args[]) {
		try {
			SessionFactory factory = new Configuration().configure().buildSessionFactory();
			Session session = factory.openSession();
			Transaction tx = session.beginTransaction();
	
			Director d1 = new Director("RajaMouli");
			Movie m1 = new Movie("Bahubali Part-1");
			Actor a1 = new Actor("Prabhas");
			Actor a2 = new Actor("Rana");
			 m1.setDirector(d1);
			 List<Actor> set1 = new ArrayList<>();
			 set1.add(a1);
			 set1.add(a2);
			 
			 m1.setActors(set1);
			 //************//*********
			
			Movie m2 = new Movie("RRR");
			Actor a11 = new Actor("Ram Charan");
			Actor a12 = new Actor("NTR");
			 m2.setDirector(d1);
			 List<Actor> set2 = new ArrayList<>();
			 set2.add(a11);
			 set2.add(a12);
			 
			 m2.setActors(set2);
			 
			 session.save(d1);
			 session.save(m1);
			 session.save(m2);
			 session.save(a1);
			 session.save(a2);
			 session.save(a11);
			 session.save(a12);
			 
			 
			
			
			
			
			
		     tx.commit();
		     session.close();
		}catch(Exception e) {
			System.out.println("Error in test:"+e.getMessage());
		}
	}
}
