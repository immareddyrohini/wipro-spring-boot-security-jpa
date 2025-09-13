package com.gl.m2m;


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
		 /**
		  * Employee e1 = new Employee("e1");
		  * PanCard p1 = new PanCard("PAN01");
		  * e1.set(p1);
		  * p1.set(e1);
		  * session.save(e1);
		  * */
		 Employee e3 = session.get(Employee.class, 3);
		 session.delete(e3);
		
	     tx.commit();
	     session.close();
	}catch(Exception e) {
		System.out.println("Error in test:"+e.getMessage());
	}
}
}
