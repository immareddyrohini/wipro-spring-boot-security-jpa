package com.gl.animal;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {
public static void main(String args[]) {
	ApplicationContext context1 = new ClassPathXmlApplicationContext("AppContext.xml");
	
	Animal a1 = context1.getBean("animalClass",Animal.class);
	
	a1.eat();
	a1.sleep();
	try {
	a1.run();}
	catch(Exception e) {
		System.out.println("error:"+e.getMessage());
	}
	//a1.run(3);
}
}
