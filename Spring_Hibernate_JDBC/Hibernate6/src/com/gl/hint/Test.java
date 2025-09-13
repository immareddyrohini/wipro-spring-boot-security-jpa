package com.gl.hint;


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
		/**Gender gender1 = new Gender("Male");
		Gender gender2 = new Gender("Female");
		session.save(gender1);
		session.save(gender2);
		
		Student s1 = new Student("Rishik",gender1);
		Student s2 = new Student("Apple",gender2);
		Student s3 = new Student("Ishu",gender2);
		Student s4 = new Student("Alekhya",gender2);
		Student s5 = new Student("Karthik",gender1);
		
		session.save(s1);
		session.save(s2);
		session.save(s3);
		session.save(s4);
		session.save(s5);
		
		Vehicle v1 = new Vehicle("Bicycle",s1);
		Vehicle v2 = new Vehicle("Car",s2);
		Vehicle v3 = new Vehicle("Bike",s3);
		Vehicle v4 = new Vehicle("Scooty",s4);
		Vehicle v5 = new Vehicle("Mercedez",s5);
		
		session.save(v1);
		session.save(v2);
		session.save(v3);
		session.save(v4);
		session.save(v5);
		
		Course c1 = new Course("Java");
		Course c2 = new Course("Python");
		Course c3 = new Course("MySQL");
		Course c4 = new Course("DevOps");
		
		session.save(c1);
		session.save(c2);
		session.save(c3);
		session.save(c4);
		
        Student s1 = new Student("s1");
		Student s2 = new Student("s2");
		Student s3 = new Student("s3");
		Student s4 = new Student("s4");
		
		
		
		List<Course> set1 = new ArrayList<Course>();
		set1.add(c1);
		set1.add(c2);
		List<Course> set2 = new ArrayList<Course>();
		set2.add(c1);
		set2.add(c3);
		set2.add(c4);
		List<Course> set3 = new ArrayList<Course>();
		set3.add(c2);
		set3.add(c3);
		set3.add(c4);
		
		s1.setCourses(set1);
		s2.setCourses(set2);
		s3.setCourses(set3);
		s4.setCourses(set1);
		
		
		session.save(s1);
		session.save(s2);
		session.save(s3);
		session.save(s4);*/
		// --- Fetch existing gender --
	    Gender male = session.get(Gender.class, 1);   // assuming id=1 -> Male
        Gender female = session.get(Gender.class, 2); // assuming id=2 -> Female

        // --- Fetch existing students ---
        Student s1 = session.get(Student.class, 6);
        Student s2 = session.get(Student.class, 7);
        Student s3 = session.get(Student.class, 8);
        Student s5 = session.get(Student.class, 9);
        Student s4 = session.get(Student.class, 4);

        // --- Update gender mapping ---
        s1.setGenderO(male);
        s2.setGenderO(female);
        s3.setGenderO(female);
        s4.setGenderO(female);
        s5.setGenderO(female);

        // --- Save updates ---
        session.update(s1);
        session.update(s2);
        session.update(s3);
        session.update(s4);
        session.update(s5);
		
		
		
		
		
		
		
		
		
		
		
		
	     tx.commit();
	     session.close();
	}catch(Exception e) {
		System.out.println("Error in test:"+e.getMessage());
	}
}
}
