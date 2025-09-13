package com.gl.servlet;
import java.sql.PreparedStatement;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class movieServlet extends HttpServlet {
  public void doGet(HttpServletRequest req,HttpServletResponse res) {
	//read the inputs
	  //int id = Integer.parseInt(req.getParameter("id"));
	  String name = req.getParameter("name");
	  Double budget = Double.parseDouble(req.getParameter("budget"));
	  Double length = Double.parseDouble(req.getParameter("length"));
		
	  //want to store this information inside a databse
	  String url = "jdbc:mysql://localhost:3306/wipro_2025_java_web";
	  String username ="root";
	  String password ="Gosgow@200215";
	  
	  try {
		  Class.forName("com.mysql.cj.jdbc.Driver");
		  
				  Connection con = DriverManager.getConnection(url, username, password);
				            String insertSql = "INSERT INTO movie (name,budget,length) VALUES (?, ?, ?)";
				           PreparedStatement ps = con.prepareStatement(insertSql);
		  //ps.setInt(1, id);
          ps.setString(2, name);
          ps.setDouble(3, budget);
          ps.setDouble(4, length);
          ps.executeUpdate(); 
          ps.close();
          con.close();
	  }
	  catch(Exception e) {
		  System.out.println("Errror in db action: "+e.getMessage());
	  }
	  
	  //req.setAttribute("id", id);
      req.setAttribute("name", name);
      req.setAttribute("budget", budget);
      req.setAttribute("length", length);
      
		//send the information to another JSP
	    RequestDispatcher rd = req.getRequestDispatcher("movie-info.jsp");
	    try {
	    	rd.forward(req, res);
	    	
	    }catch(ServletException ex) {
	    	ex.printStackTrace();
	    } catch(IOException e)
	    {
	    	e.printStackTrace();
	    }
  }
}
