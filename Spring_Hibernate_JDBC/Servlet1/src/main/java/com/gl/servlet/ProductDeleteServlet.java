package com.gl.servlet;

import javax.servlet.http.HttpServletResponse;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;

public class ProductDeleteServlet extends HttpServlet{
   public void doGet(HttpServletRequest req, HttpServletResponse res) {
	   int id = Integer.parseInt(req.getParameter("id"));
	   
	      String url = "jdbc:mysql://localhost:3306/wipro_2025_java_web";
		  String username ="root";
		  String password ="Gosgow@200215";
		  try {
		  Class.forName("com.mysql.cj.jdbc.Driver");
		  Connection con = DriverManager.getConnection(url, username, password);
		  
		  String insertSql = "DELETE FROM product WHERE id= ?";
		  PreparedStatement ps = con.prepareStatement(insertSql);
		  
		  ps.setInt(1,id);
		  ps.execute();
         
		  
		  PrintWriter pw = res.getWriter();
		  pw.write("<html> <body>");
		  pw.write("<h4>Data deleted</h4>");
		  pw.write("<a href = 'product-list'> View Products</a>");
		  pw.write("</body> </html>");
		  }
		  catch(Exception ex) {
			  System.out.println("Error is ProductDeleteServlet"+ex.getMessage());
		  }
   }
}
