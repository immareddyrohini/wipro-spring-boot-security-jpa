package com.gl.bep;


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
		 
		PanCard p1 = new PanCard("PAN001");
		Employee e1 = new Employee("M001",p1);
		Bank b1 = new Bank("987AS52",e1);
		Bank b2 = new Bank("987AS53",e1);
		
		session.save(b1);
		session.save(b2);
		
		
		
	     tx.commit();
	     session.close();
	}catch(Exception e) {
		System.out.println("Error in test:"+e.getMessage());
	}
}
}
