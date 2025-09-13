package com.gl.bep;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	
	public Employee() {
		
	}
	
	public Employee(String name) {
		this.name= name;
	}
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="pan_id")
	private PanCard panCard;
    public Employee(String name, PanCard panCard) {
		this.name=name;
		this.panCard=panCard;
	}
	
	@OneToMany(mappedBy="employee")
	private List<Bank> banks;
	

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
	public PanCard getPanCard() {
		return panCard;
	}
	public void setPanCard(PanCard panCard) {
		this.panCard = panCard;
	}
	
	
}





public Order(String orderNumber){
	this.orderNumber = orderNumber;
}
