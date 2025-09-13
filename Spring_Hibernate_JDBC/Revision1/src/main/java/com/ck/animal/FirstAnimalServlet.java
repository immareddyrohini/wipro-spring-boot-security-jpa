package com.ck.animal;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.security.auth.message.callback.PrivateKeyCallback.Request;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class FirstAnimalServlet extends HttpServlet{
  public void doPost(HttpServletRequest req, HttpServletResponse res) {
	  String name = req.getParameter("name");
	  int age = Integer.parseInt(req.getParameter("age"));
	  String color = req.getParameter("color");
	  
	  //Database Connection
	  String url = "jdbc:mysql://localhost:3306/wipro_2025_java_web";
	  String username = "root";
	  String password = "Gosgow@200215";
	  try {
		  Class.forName("com.mysql.cj.jdbc.Driver");
		  Connection con = DriverManager.getConnection(url, username,password);
		   String createAnimalTable = "CREATE TABLE animal ("+"id INT AUTO_INCREMENT PRIMARY KEY,"+" name VARCHAR(100),"+"age INT,"+"color VARCHAR(20)"+")";
		   PreparedStatement psc = con.prepareStatement(createAnimalTable);
		   psc.execute();
		   psc.close();
		   
		   String insertDetails = "INSERT INTO animal (name, age, color) VALUES(?,?,?)";
		   PreparedStatement ps = con.prepareStatement(insertDetails);
		   
		   ps.setString(1, name);
		   ps.setInt(2, age);
		   ps.setString(3,color);
		   ps.executeUpdate();
		   ps.close();
		   con.close();
		  
		  
	  }catch(Exception e) {
		  System.out.println("Error in FirstAnimalServlet"+e.getMessage());
	  }
	  
	  
	  req.setAttribute("name", name);
	  req.setAttribute("age", age);
	  req.setAttribute("color", color);
	  
	  RequestDispatcher rd = req.getRequestDispatcher("animal-info.jsp");
	  try {
	  rd.forward(req, res);}
	  catch(ServletException e){
		  e.printStackTrace();
	  }
	  catch(IOException e) {
		  e.printStackTrace();
	  }
	  
  }
}
