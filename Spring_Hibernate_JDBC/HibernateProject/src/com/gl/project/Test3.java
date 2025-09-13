package com.gl.project;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Test3 {
	public static void main(String args[]) {
		try {
			SessionFactory factory = new Configuration().configure().buildSessionFactory();
			Session session = factory.openSession();
			Transaction tx = session.beginTransaction();
	        
			Actor actor = session.get(Actor.class,2);
			System.out.println("Actor name:"+actor.getName());
			
			for(Movie tempMovie:actor.getMovies()) {
				System.out.println("Movie "+tempMovie.getName() + " - directed by:" + tempMovie.getDirector().getName());
				
			}
			
			
			
			
			
			
		     tx.commit();
		     session.close();
		}catch(Exception e) {
			System.out.println("Error in test:"+e.getMessage());
		}
	}
}
