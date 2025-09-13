package com.gl.hibers;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestMM {
	public static void main(String args[]) {
		try {
			SessionFactory factory = new Configuration().configure().buildSessionFactory();
			Session session = factory.openSession();
			 Transaction tx = session.beginTransaction();
			 Member m1 = new Member("M1");
			 Member m2 = new Member("M2");
			 Member m3 = new Member("M3");
			 Member m4 = new Member("M4");
			 Member m5 = new Member("M5");
			 Member m6 = new Member("M6");
			 
			 Project p1 =new Project("P1");
			 Project p2 =new Project("P2");
			 Project p3 =new Project("P3");
			 
			 List<Member> set1 = new ArrayList<>();
			 set1.add(m1);
			 set1.add(m2);
			 set1.add(m3);
			 
			 List<Member> set2 = new ArrayList<>();
			 set2.add(m4);
			 set2.add(m5);
		
			 
			 List<Member> set3 = new ArrayList<>();
			 set3.add(m6);
			 set3.add(m1);
			 set3.add(m4);
			 
			 p1.setMembers(set1);
			 p2.setMembers(set2);
			 p3.setMembers(set3);
			 
			 session.save(m1);
			 session.save(m2);
			 session.save(m3);
			 session.save(m4);
			 session.save(m5);
			 session.save(m6);
			 
			 session.save(p1);
			 session.save(p2);
			 session.save(p3);
			 
		     tx.commit();
		     session.close();
		}catch(Exception e) {
			System.out.println("Error in test:"+e.getMessage());
		}
	}
}
