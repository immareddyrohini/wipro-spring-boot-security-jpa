package com.gl.servlet;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ProductServlet extends HttpServlet {
  public void doGet(HttpServletRequest req,HttpServletResponse res) {
	//read the inputs
	  String name = req.getParameter("name");
	  double price = Double.parseDouble(req.getParameter("price"));
	  double discount = Double.parseDouble(req.getParameter("discount"));
	  double unit = Double.parseDouble(req.getParameter("unit"));
		
		//calculate the product final total
	  double productPrice = price - discount;
	  double productTotal = productPrice * unit ;
	  //want to store this information inside a databse
	  String url = "jdbc:mysql://localhost:3306/wipro_2025_java_web";
	  String username ="root";
	  String password ="Gosgow@200215";
	  
	  try {
		  Class.forName("com.mysql.cj.jdbc.Driver");
		  
				  Connection con = DriverManager.getConnection(url, username, password);
				  //String insertSql = "CREATE TABLE IF NOT EXISTS product (" +
						  String createTableSql = "CREATE TABLE IF NOT EXISTS product (" +
				                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
				                    "name VARCHAR(100), " +
				                    "price DOUBLE, " +
				                    "discount DOUBLE, " +
				                    "unit DOUBLE" +
				                    ")";
				            PreparedStatement psCreate = con.prepareStatement(createTableSql);
				            psCreate.execute();
				            psCreate.close();
		
				            // 2️⃣ Insert data
				            String insertSql = "INSERT INTO product (name, price, discount, unit) VALUES (?, ?, ?, ?)";
				           PreparedStatement ps = con.prepareStatement(insertSql);
				        
				          

		  ps.setString(1, name);
          ps.setDouble(2, price);
          ps.setDouble(3, discount);
          ps.setDouble(4, unit);
          ps.executeUpdate(); 
          ps.close();
         con.close();
	  }
	  catch(Exception e) {
		  System.out.println("Errror in db action: "+e.getMessage());
	  }
	  
	  req.setAttribute("name", name);
      req.setAttribute("price", price);
      req.setAttribute("discount", discount);
      req.setAttribute("unit", unit);
      req.setAttribute("productPrice", productPrice);
      req.setAttribute("productTotal", productTotal);
     
		
		//send the information to another JSP
	    RequestDispatcher rd = req.getRequestDispatcher("product-info.jsp");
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
