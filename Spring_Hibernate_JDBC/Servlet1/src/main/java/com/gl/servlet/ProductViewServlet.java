package com.gl.servlet;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;


import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ProductViewServlet extends HttpServlet {
  public void doGet(HttpServletRequest req,HttpServletResponse res) {
	  try {
		  String url = "jdbc:mysql://localhost:3306/wipro_2025_java_web";
		  String username ="root";
		  String password ="Gosgow@200215";
		  
		  Class.forName("com.mysql.cj.jdbc.Driver");
		  Connection con = DriverManager.getConnection(url, username, password);
	      
		  String selectsql = "select * from product";
		  Statement stmt = con.createStatement();
		  ResultSet rs = stmt.executeQuery(selectsql);
		  
		  req.setAttribute("resultset", rs);
		  RequestDispatcher rd = req.getRequestDispatcher("product-list.jsp");
		    	rd.forward(req, res);
	  
	  } catch(Exception ex) {
		  System.err.println("error in ProductViewServlet :"+ ex.getMessage());
	  }
	  
  }
	
		
				
}
