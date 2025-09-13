package com.gl.hint;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

@Entity
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String name;
	
	@ManyToOne
	@JoinColumn(name="gender_id")
	private Gender genderO;
	
	@OneToOne(mappedBy="student")
	private Vehicle vehicle;
	
	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(name = "student_course", joinColumns =  @JoinColumn(name = "student_id"), inverseJoinColumns = @JoinColumn(name = "courses_id"))
	private List<Course> courses;
	

	//constructors
	public Student() {
		
	}
    public Student(String name) {
		this.name = name;
	}
    public Student(String name,Gender genderO) {
  	   this.name=name;
  	   this.genderO = genderO;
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
	public Gender getGenderO() {
		return genderO;
	}
	public void setGenderO(Gender genderO) {
		this.genderO = genderO;
	}
	public Vehicle getVehicle() {
		return vehicle;
	}
	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}
	public List<Course> getCourses() {
		return courses;
	}
	public void setCourses(List<Course> courses) {
		this.courses = courses;
	}
	
    
}
