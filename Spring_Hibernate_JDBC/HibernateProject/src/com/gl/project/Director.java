package com.gl.project;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
//import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;

@Entity
public class Director {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String name;
	
	@OneToMany(mappedBy = "director")
	//@JoinColumn(name="movie_id")
	private List<Movie> movies;
	 public Director() {
		 
	 }
	 public Director(String name) {
		 this.name = name;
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
	 public List<Movie> getMovies() {
		 return movies;
	 }
	 public void setMovies(List<Movie> movies) {
		 this.movies = movies;
	 }
	
}
