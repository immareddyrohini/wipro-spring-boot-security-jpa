package com.gl.hint;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Gender {
	@Id
	@GeneratedValue(strategy = GenerationType .IDENTITY)
	private int id;
	
	private String gender;
	
	@OneToMany(mappedBy="genderO")
	private List<Student> students;
	
	//Constructors
	
	public Gender() {
		
	}
    public Gender(String gender) {
		this.gender=gender;
	}
   
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public List<Student> getStudents() {
		return students;
	}
	public void setStudents(List<Student> students) {
		this.students = students;
	}
   
	
	
}
