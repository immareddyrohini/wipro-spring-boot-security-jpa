package com.gl.news;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class testFile {
  public static void main(String args[]) {
	  ApplicationContext context1 = new ClassPathXmlApplicationContext("AppContext.xml");
	  
	  System.out.println("****Context-1****");
	  Automobile a1 = context1.getBean("autoMobile",Automobile.class);
	  a1.name = "car";
	  a1.color = "red";
	  
	  Animal a2 = context1.getBean("animal",Animal.class);
	  a2.name="dog";
	  a2.color="brown";
	  
	  System.out.println("Automobile name:"+a1.name);
	  System.out.println("Automobile color:"+a1.color);
	  System.out.println("Animal name:"+a2.name);
	  System.out.println("Animal color:"+a2.color);
			  
  }
}
