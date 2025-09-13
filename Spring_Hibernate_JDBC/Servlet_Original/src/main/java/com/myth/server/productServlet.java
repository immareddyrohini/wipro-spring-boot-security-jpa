package com.myth.server;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class productServlet extends HttpServlet{
  public void doGet(HttpServletRequest req, HttpServletResponse res) {
	  
	  //getting values i.e requested from HTML to JAVA
	  String name = req.getParameter("name");
      Double price = Double.parseDouble(req.getParameter("price"));
      Double discount = Double.parseDouble(req.getParameter("discount"));
      Double unit = Double.parseDouble(req.getParameter("unit"));
      
      //calculation
      Double productPrice = price-discount;
      Double productTotal = productPrice*unit;
      //Database connection
      String url ="jdbc:mysql://localhost:3306/wipro_2025_java_web";
      String username= "root";
      String password = "Gosgow@200215";
      
      try {
    	  Class.forName("com.mysql.cj.jdbc.Driver");
    	  
    	  Connection con = DriverManager.getConnection(url,username,password);
    	  String insertSql = "INSERT INTO pro(name,price,discount,unit)  VALUES(?,?,?,?)";
    	  PreparedStatement ps = con.prepareStatement(insertSql);
    	  ps.setString(1,name);
    	  ps.setDouble(2, price);
    	  ps.setDouble(3, discount);
    	  ps.setDouble(4, unit);
    	  ps.executeUpdate();
    	  ps.close();
    	  con.close();
    	  
      }catch(Exception e) {
    	  e.printStackTrace();
      }
      
      req.setAttribute("name", name);
      req.setAttribute("price", price);
      req.setAttribute("discount",discount);
      req.setAttribute("unit", unit);
      req.setAttribute("productPrice", productPrice);
      req.setAttribute("productTotal",productTotal);
      
      RequestDispatcher rd = req.getRequestDispatcher("productInfo.jsp");
      try {
      rd.forward(req, res);
      }catch(ServletException ex) {
    	 ex.printStackTrace();
      }catch(IOException ex) {
    	  ex.printStackTrace();
      }
  
  }
}
