package com.gl.project;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Test2 {
	public static void main(String args[]) {
		try {
			SessionFactory factory = new Configuration().configure().buildSessionFactory();
			Session session = factory.openSession();
			Transaction tx = session.beginTransaction();
	        
			Director director = session.get(Director.class, 1);
			
			System.out.println("Dir Name:"+director.getName());
			
			for(Movie tempMovie:director.getMovies()) {
				System.out.println("====== " + tempMovie.getName()+" ======");
				
				for(Actor tempActor : tempMovie.getActors()) {
					System.out.println(" ** "+tempActor.getName());
				}
			}
			
			
			
			
			
		     tx.commit();
		     session.close();
		}catch(Exception e) {
			System.out.println("Error in test:"+e.getMessage());
		}
	}
}
