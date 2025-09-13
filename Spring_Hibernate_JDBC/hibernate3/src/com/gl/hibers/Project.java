package com.gl.hibers;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinTable;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;

@Entity
public class Project {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private int id;
 private String name;
 
 public Project() {
	 
 }
 
 @ManyToMany
 @JoinTable(name = "member_project", joinColumns = @JoinColumn(name="project_id"), inverseJoinColumns = @JoinColumn(name="member_id"))
List<Member> projects;

 public Project(String name) {
	// TODO Auto-generated constructor stub
	 this.name=name;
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

 public List<Member> getMembers() {
	return projects;
 }


 public void setMembers(List<Member> members) {
	this.projects = projects;
 }
 
}
