package com.gl.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class StudentReadServlet extends HttpServlet {
  public void doPost(HttpServletRequest req, HttpServletResponse res) {
	  String name = req.getParameter("name");
	  int age = Integer.parseInt(req.getParameter("age"));
	  String mobile = req.getParameter("mobile");
	  String email = req.getParameter("email");
	  
	  /*try {
		  PrintWriter pw = res.getWriter();
		  pw.write("<html> <head> <title>Reply from servlet </title></head><body>");
		  pw.write("name :"+name); 
		  pw.write("age :"+age); 
		  pw.write("mobile :"+mobile); 
		  pw.write("email :"+email); 
		  pw.write("</body> </html>");
		  pw.close();
	  }
	  catch(Exception ex) {
		  System.err.println("Error: "+ex.getMessage());
	  }
	  System.out.println("name :"+name);
	  System.out.println("age :"+age);
	  System.out.println("mobile :"+mobile);
	  System.out.println("email :"+email);*/
	  
	  //sending/transfer from servlet to JSP
	  req.setAttribute("mobile", mobile);
	  req.setAttribute("name", name);
	  req.setAttribute("age", age);
	  req.setAttribute("email", email);
	  
	  RequestDispatcher rd = req.getRequestDispatcher("printstudent.jsp");
	  
	  try {
		  rd.forward(req, res);
	  } catch(ServletException e) {
		  e.printStackTrace();
	  } catch(IOException e) {
		  e.printStackTrace();
	  }
  }
}
