package com.nit.gow.main;

import com.nit.gow.exception.DBException;
import com.nit.gow.pojo.Course.Course;
import com.nit.gow.pojo.DAO.courseDAO;

import java.util.ArrayList;
import java.util.Scanner;

public class Admin{
	public static void main(String[] args) {
		try {
			courseDAO dao = new courseDAO();
			dao.openConnection();
			dao.prepareStatements();
			System.out.println("DAO object is created and initialized with con and pstmt objects");
			Scanner sc = new Scanner(System.in);
			loop: while(true) {
				try {
					System.out.println("\nchoose an option");
					System.out.println("1.create course");
					System.out.println("2.select one course");
					System.out.println("3.select all courses");
					System.out.println("4.update course");
					System.out.println("5.delete course");
					System.out.println("6.exit");
					System.out.println("Enter option:");
					int option = sc.nextInt();sc.nextLine();
					switch(option) {
					case 1:{
						Course course = new Course();
						System.out.println("enter course name:");
						course.setCourseName(sc.nextLine());
						System.out.println("enter course fee:");
						course.setCourseFee(sc.nextDouble());
						dao.create(course);
						System.out.println("course details are succesfully stored.");
						break;
					}
					case 2:{
						Course course = new Course();
						System.out.println("enter course name:");
						course.setCourseName(sc.nextLine());
						System.out.println(course.getCourseName()+"details");
						course.toString();
						break;
					}
					case 3:{
						System.out.println("\t\tAll Course Details");
						System.out.println("=================================================");
						System.out.println("course_ID\tcourse_name\t\tcourse_fee");
						System.out.println("=================================================");
						ArrayList<Course> courseList = dao.getAllCourses();
						for(Course course:courseList) {
							System.out.println(" "+course.getCourseID()+"\t\t"+course.getCourseName()+"\t"+course.getCourseFee());
						}
						System.out.println("=================================================");
						break;
					}
					case 4:{
						System.out.println("enetr the course name whose details you want to update");
						String oldCourseName =sc.nextLine();
						Course course = new Course();
						System.out.println("enter the course name you want to update");
						course.setCourseName(sc.nextLine());
						System.out.println("enter the course fee to update:");
						course.setCourseFee(sc.nextDouble());sc.nextLine();
						dao.update(oldCourseName, course);
						System.out.println(oldCourseName+" details are updated");
						break;
					}
					case 5:
						System.out.println("enter the course name to delete");
						String courseName = sc.nextLine();
						dao.delete(courseName);
						System.out.println(courseName+" is deleted");
						break;
					
					case 6:
						dao.closePreparedStatements();
						dao.closeConnection();
						System.out.println("\nthank you visit again");
						break loop;
						
					default:
						System.out.println("invalid option");
					}
				}catch(DBException e) {
					System.out.println(e.getMessage());
				}
				pause();
			}
		}catch(DBException e) {
			System.out.println(e.getMessage());
		}
	}

	private static void pause() {
		try {
			Thread.sleep(2000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		
	}
}