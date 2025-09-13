package com.gl.servlet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ProductEditServlet extends HttpServlet{
	public void doGet(HttpServletRequest req, HttpServletResponse res) {
		try {
			int id = Integer.parseInt(req.getParameter("id"));
			 String url = "jdbc:mysql://localhost:3306/wipro_2025_java_web";
			 String username = "root";
			 String password = "Gosgow@200215";
			 
			 Class.forName("com.mysql.cj.jdbc.Driver");
			 
			 Connection con = DriverManager.getConnection(url, username, password);
			 String sql = "SELECT * FROM product WHERE id=?";
			 PreparedStatement ps = con.prepareStatement(sql);
			 ps.setInt(1, id);
			 
			 ResultSet rs = ps.executeQuery();
			 String name="";
			 double price=0;
			 double discount=0;
			 double unit=0;
			 
			 while(rs.next()) {
				 name=rs.getString("name");
				 price=rs.getDouble("price");
				 discount=rs.getDouble("Discount");
				 unit=rs.getDouble("unit");
			 }
			 
			 req.setAttribute("id", id);
			 req.setAttribute("name", name);
			 req.setAttribute("price", price);
			 req.setAttribute("Discount", discount);
			 req.setAttribute("unit", unit);
			 
			 RequestDispatcher rd = req.getRequestDispatcher("product-edit.jsp");
			 rd.forward(req, res);
		}
		catch(Exception ex) {
			System.out.println("Error:"+ex.getMessage());
		}
	}
  
}
