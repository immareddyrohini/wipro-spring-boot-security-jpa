package com.gl.spr;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {
public static void main(String args[]) {
	ApplicationContext context1 = new ClassPathXmlApplicationContext("AppContext.xml");
	System.out.println("****A1****");
	AutoMobile a1 = context1.getBean("auto1", AutoMobile.class);
	System.out.println("a1 color:"+a1.color);
	System.out.println("a1 mileage"+a1.mileage);
	
	System.out.println("****A2****");
	AutoMobile a2 = context1.getBean("auto2", AutoMobile.class);
	System.out.println("a2 color:"+a2.color);
	System.out.println("a2 mileage"+a2.mileage);
	
	
	System.out.println("****A3****");
	AutoMobile a3 = context1.getBean("auto3", AutoMobile.class);
	System.out.println("a3 color:"+a3.color);
	System.out.println("a3 mileage"+a3.mileage);
}
}
