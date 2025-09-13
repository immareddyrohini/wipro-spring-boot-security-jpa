package com.gl.m2m;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Passport {
@Id
@GeneratedValue(strategy = GenerationType.TABLE)

private int id;
private String passportNumber;
    
@OneToOne(mappedBy = "passport")
private Person person; 

    public Passport() {}
	public Passport(String passportNumber) {
		this.passportNumber = passportNumber;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getPassportNumber() {
		return passportNumber;
	}
	public void setPassportNumber(String passportNumber) {
		this.passportNumber = passportNumber;
	}
	

}
