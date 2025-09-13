package com.gl.m2m;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType .IDENTITY)
    private int id;
	private String name;
	
	@OneToOne(mappedBy="emp",cascade = CascadeType.ALL)
	private PanCard pancard1;
	
	public Employee() {
	}
	public Employee(String name) {
	this.name= name; 
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public PanCard getPancard() {
		return pancard1;
	}
	public void setPancard(PanCard pancard1) {
		this.pancard1 = pancard1;
	}
	
}
