package com.gl.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {
public static void main(String args[]) {
	ApplicationContext context1 = new ClassPathXmlApplicationContext("AppContext.xml");
	
	System.out.println("---C1---");
	
	counter c1 = context1.getBean("myCounter", counter.class);
	c1.increaseCount();
	c1.increaseCount();
	 
System.out.println("---C2---");
	
	counter c2 = context1.getBean("myCounter", counter.class);
	c2.increaseCount();
	c2.increaseCount();
	
	System.out.println("***context2****");
	ApplicationContext context2 = new ClassPathXmlApplicationContext("AppContext.xml");
	
	System.out.println("---C3---");
	
	counter c3 = context2.getBean("myCounter", counter.class);
	c3.increaseCount();
	c3.increaseCount();
	 
System.out.println("---C4---");
	
	counter c4 = context2.getBean("myCounter", counter.class);
	c4.increaseCount();
	c4.increaseCount();
	
	System.out.println("********MyBall******");
	
System.out.println("---C5---");
	
	counter c5 = context2.getBean("myBall", counter.class);
	c5.increaseCount();
	c5.increaseCount();
	 
System.out.println("---C6---");
	
	counter c6 = context2.getBean("myBall", counter.class);
	c6.increaseCount();
	c6.increaseCount();
	System.out.println("********Prototype******");
	ApplicationContext context3 = new ClassPathXmlApplicationContext("AppContext.xml");
System.out.println("---C7---");
	
	counter c7 = context3.getBean("myCounter", counter.class);
	c7.increaseCount();
	c7.increaseCount();
	 
System.out.println("---C8---");
	
	counter c8 = context3.getBean("myCounter", counter.class);
	c8.increaseCount();
	c8.increaseCount();

}
}
