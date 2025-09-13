package com.gl.animal;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class AOPConfig {
	
 @Before("execution(public * com.gl.animal.Animal.*(..))")
 public void logBeforeeat() {
	 System.out.println("eat method is about to be called");
 }
 
 @AfterThrowing("execution(public * com.gl.animal.Animal.run(..))")
 public void logErrorThrown() {
 	 System.out.println("I'm called when there is error in run method");
 } 

 

}
