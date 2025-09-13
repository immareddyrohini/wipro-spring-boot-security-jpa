package com.gl.secure;

import java.io.PrintWriter;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class SecureServlet extends HttpServlet{

	public void doGet(HttpServletRequest req, HttpServletResponse res) {

		try {

			HttpSession session = req.getSession();

			String loginUser = (String) session.getAttribute("loginuser");

			

			if(loginUser == null){

				res.sendRedirect("login.jsp");

			}

			

			PrintWriter pw = res.getWriter();

			pw.write("i am secure");

			pw.close();

			

		} catch (Exception e) {

			System.out.println("error: "+e.getMessage());

		}

	}

 

}