package com.gl.age;



public class Counter {

	

	int age=0;

	public void addAge()

	{

		System.out.println("My age is adding");

		age++;

	}

	

	public  void lessAge()

	{
		System.out.println("My age is decreasing");
		age--;

	}

	public void printAge()

	{
		System.out.println("My age is printing");
		System.out.println("Age:"+age);

	}

	public int getAge()

	{
		System.out.println("My age is returning");
		return age;

	}

	

	public void div(int a,int b)

	{
		System.out.println("dividing");
		System.out.println("div:"+(a/b));

	}

 

}