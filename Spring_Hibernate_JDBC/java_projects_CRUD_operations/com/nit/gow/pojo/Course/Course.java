package com.nit.gow.pojo.Course;
 public class Course{
	 private int courseID;
	 private String courseName;
	 private double courseFee;
	 public Course() {
		 
	 }
	public int getCourseID() {
		return courseID;
	}
	public void setCourseID(int courseID) {
		this.courseID = courseID;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public double getCourseFee() {
		return courseFee;
	}
	public void setCourseFee(double courseFee) {
		this.courseFee = courseFee;
	}
	 
	@Override
	public String toString() {
		return "course(" +courseID+ "," +courseName+ "," +courseFee+ "," + ")";
	}
	
 }