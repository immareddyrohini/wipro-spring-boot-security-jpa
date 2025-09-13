package com.nit.gow.pojo.DAO;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Properties;

import com.nit.gow.exception.DBException;
import com.nit.gow.pojo.Course.Course;
public class courseDAO{
	private Connection conn;
	private PreparedStatement insertPstmt;
	private PreparedStatement selectPstmt,selectAllPstmt;
	private PreparedStatement updatePstmt;
	private PreparedStatement deletePstmt;
	
	static {
		try {
			System.setErr(new PrintStream(new FileOutputStream("error.log")));
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	//openConnection()
	public void openConnection() throws DBException{
		try {
			Properties props = new Properties(); 
			props.load(new FileReader("driverinfo.properties"));
			
			final String DRIVER = props.getProperty("DRIVER");
			final String DB_URL = props.getProperty("DB_URL");
			final String DB_USN = props.getProperty("DB_USN");
			final String DB_PWD = props.getProperty("DB_PWD");
			
			Class.forName(DRIVER);
			conn = DriverManager.getConnection(DB_URL,DB_USN,DB_PWD);		
		}
		catch(IOException e) {
			e.printStackTrace();
			throw new DBException("Error:file is missing,contact admin");
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
			throw new DBException("Server Error:DB driver is missing,contact admin");
		}
		catch(SQLException e) {
			e.printStackTrace();
			throw new DBException("Server Error:DB connection details are wrong,contact admin");
		}
	}

	//closeConnection
	
	public void closeConnection() {
		try {
			if(conn!=null) {
				conn.close();
				conn = null;
			}
		}catch(SQLException e) {
			
		}
	}
	
	//prepareStatements
	public void prepareStatements() throws DBException{
		try {
			insertPstmt = conn.prepareStatement( """
					INSERT INTO Course(course_id,course_name,course_fee) VALUES(Course_SEQ.nextval,?,?)
					""");
			selectPstmt = conn.prepareStatement("""
					SELECT course_id,course_name,course_fee FROM Course WHERE Course_id=?
					""");
			selectAllPstmt = conn.prepareStatement("""
					SELECT course_id.course_name,course_fee FROM Course ORDER BY course_id
					""");
			updatePstmt = conn.prepareStatement("""
					UPDATE course SET course_name=?,course_fee WHERE course_name=?
					""");
			deletePstmt = conn.prepareStatement("""
					DELETE FROM Course WHERE course_name=?
					""");
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("Server Error: Queries syntax mistake,contact admin");
		}
	}
	
	//closePreparedStatements
	public void closePreparedStatements() {
		try {
			if(insertPstmt!=null) {
				insertPstmt.close();
				insertPstmt=null;}
		}catch(SQLException e) {}
	
	    try {
		if(selectPstmt!=null) {
			selectPstmt.close();
			selectPstmt=null;}
	}catch(SQLException e) {}
	    try {
			if(selectAllPstmt!=null) {
				selectAllPstmt.close();
				selectAllPstmt=null;}
		}catch(SQLException e) {}
	    try {
			if(updatePstmt!=null) {
				updatePstmt.close();
				updatePstmt=null;}
		}catch(SQLException e) {}
	    try {
			if(deletePstmt!=null) {
				deletePstmt.close();
				deletePstmt=null;}
		}catch(SQLException e) {}    
}
	//Create 
	public int create(Course course) throws DBException{
		try {
			insertPstmt.setString(1, course.getCourseName());
			insertPstmt.setDouble(1, course.getCourseFee());
			insertPstmt.executeUpdate();
			return 1;
		}catch(SQLException e) {
			e.printStackTrace();
			throw new DBException("Error:"+course.getCourseName()+" course is already existed");
		}
	}
	
	//getCourse
	public Course getCourse(String courseName) throws DBException{
		try {
			selectPstmt.setString(1,courseName);
			try(ResultSet rs = selectPstmt.executeQuery()){
				if(rs.next()) {
					Course course = new Course();course.setCourseID(rs.getInt(1));
					course.setCourseName(rs.getString(2));
					course.setCourseFee(rs.getDouble(3));
					return course;
				}
				else {
					throw new DBException("Error:"+courseName+" course is nor found");
				}
			}	
		}catch(SQLException e) {
			e.printStackTrace();
			throw new DBException("Serevr error:"+e.getMessage()+",contact admin");
		}
	}
	 //get ALL-Courses
	public ArrayList<Course> getAllCourses() throws DBException{
		ArrayList<Course> courseList = new ArrayList<>();
		try (ResultSet rs = selectPstmt.executeQuery()){
			while(rs.next()) {
				Course course = new Course();
				course.setCourseID(rs.getInt(1));
				course.setCourseName(rs.getString(2));
				course.setCourseFee(rs.getDouble(3));
				courseList.add(course);
			}
			return courseList;
		}catch(SQLException e) {
			e.printStackTrace();
			throw new DBException("Server error:"+e.getMessage()+",contact admin");
		}
	}
	//update
	public int update(String courseName,Course course) throws DBException{
		try{
		 updatePstmt.setString(1,course.getCourseName());
		 updatePstmt.setDouble(2, course.getCourseFee());
		 updatePstmt.setString(3, course.getCourseName());
		 int updateCount = updatePstmt.executeUpdate();
		 if(updateCount==0) {
			 throw new DBException(courseName+" is not found");
		 }
		 return updateCount;
		}catch(SQLException e) {
			e.printStackTrace();
			throw new DBException ("server error:"+e.getMessage()+",contact admin");
		}
	}
	
	//delete
	public int delete(String courseName) throws DBException{
		try {
			deletePstmt.setString(1,courseName);
			int deleteCount=deletePstmt.executeUpdate();
			if(deleteCount==0) {
				throw new DBException(courseName+" is not found");
			}
			return deleteCount;
		}catch(SQLException e) {
			e.printStackTrace();
			throw new DBException("server error:"+e.getMessage()+",contact admin");
		}
	}
	
	
}

	
	
	
	
