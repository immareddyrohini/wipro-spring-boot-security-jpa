package com.gl.animal;

public class Animal {
	String name;
	public Animal(String name) {
		this.name=name;	}
public void eat() {
	System.out.println(this.name+" is eating.");
}
public void sleep() {
	System.out.println(this.name+" is sleeping.");
}
public void run() throws Exception {
	 throw new Exception("error in run");
	//System.out.println(this.name+" is running.");
}
}
