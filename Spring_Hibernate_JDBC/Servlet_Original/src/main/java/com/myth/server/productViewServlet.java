package com.myth.server;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class productViewServlet extends HttpServlet {
  public void doGet(HttpServletRequest req, HttpServletResponse res) {
	  try {
		 
		  String url = "jdbc:mysql://localhost:3306/wipro_2025_java_web";

		  String username ="root";
		  String password ="Gosgow@200215";
		  
		  Class.forName("com.mysql.cj.jdbc.Driver");
		  Connection con = DriverManager.getConnection(url, username, password);
	      
		  String selectsql = "SELECT * FROM pro";
		  Statement stmt = con.createStatement();
		  ResultSet rs = stmt.executeQuery(selectsql);
		  
		  
		
		  req.setAttribute("resultset", rs);
		  RequestDispatcher rd = req.getRequestDispatcher("productList.jsp");
		    	rd.forward(req, res);
	  
	  } catch(Exception ex) {
		  ex.printStackTrace();
		  
	  }
	  
  }
}
