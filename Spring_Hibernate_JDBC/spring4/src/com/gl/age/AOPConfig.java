package com.gl.age;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class AOPConfig {
 @Before("execution(public * com.gl.age.Counter.addAge(..))")
 public void logBeforeAddAge() {
	 System.out.println("Add age is about to be called");
 }
 
 
 @After("execution(public * com.gl.age.Counter.addAge(..))")
 public void logAfterAddAge() {
	 System.out.println("Add age is called");
	 
	 
 }	 

@Before("execution(public * com.gl.age.Counter.*(..))")
public void logBeforeAll() {

	  System.out.println(" Called Before All function under Counter class");

	 }
 

 @After("execution(public * com.gl.age.Counter.*(..))")

 public void logAfterAll() {

  System.out.println(" Called After All function under Counter class");

 }
@AfterThrowing("execution(public * com.gl.age.Counter.*(..))")
public void logErrorThrown() {
	 System.out.println("I'm called when there is error");
}












}
