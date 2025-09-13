package com.gl.servlet;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ProductUpdateServlet extends HttpServlet{
  public void doGet(HttpServletRequest req, HttpServletResponse res) {
	  int id = Integer.parseInt(req.getParameter("id"));
	  String name = req.getParameter("name");
	  Double price = Double.parseDouble(req.getParameter("price"));
	  Double discount = Double.parseDouble(req.getParameter("discount"));
	  Double unit = Double.parseDouble(req.getParameter("unit"));
	  
	  String url ="jdbc:mysql://localhost:3306/wipro_2025_java_web";
	  String username = "root";
	  String password = "Gosgow@200215";
	  try{
		  Class.forName("com.mysql.cj.jdbc.Driver");
		  Connection con = DriverManager.getConnection(url, username, password);
	       String insertSql = "UPDATE product SET name=?, price=?, discount=?, unit=? where id=?";
	       PreparedStatement ps = con.prepareStatement(insertSql);
	        ps.setString(1, name);
	        ps.setDouble(2, price);
	        ps.setDouble(3, discount);
	        ps.setDouble(4, unit);
	        ps.setInt(5, id);
	        ps.executeUpdate();
	        con.close();
	        
	        PrintWriter pw = res.getWriter();
	        pw.write("<html><body>");
	        pw.write("<h4>DataUpdated<h4>");
	        pw.write("<a href='product-list'>View PRoducts</a>");
	        pw.write("</body></html>");
	  
	  }
	  catch(Exception ex) {
		  System.out.println("Error:"+ex.getMessage());
	  }
  }
}
