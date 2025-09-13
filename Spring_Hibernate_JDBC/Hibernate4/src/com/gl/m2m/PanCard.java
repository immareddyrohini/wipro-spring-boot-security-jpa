package com.gl.m2m;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity
public class PanCard {
@Id
@GeneratedValue(strategy = GenerationType.TABLE)

private int id;
private String panCardNumber;

public PanCard() {
	
}

public PanCard(String panCardNumber) {
	
	this.panCardNumber = panCardNumber;
}
@OneToOne
@JoinColumn(name="pan_emp")
private Employee emp;
public Employee getEmp() {
	return emp;
}

public void setEmp(Employee emp) {
	this.emp = emp;
}

public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public String getPanCardNumber() {
	return panCardNumber;
}

public void setPanCardNumber(String panCardNumber) {
	this.panCardNumber = panCardNumber;
}
}
