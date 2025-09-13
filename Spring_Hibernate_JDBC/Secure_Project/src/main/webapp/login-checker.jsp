<%
String loginUser = (String) session.getAttribute("loginuser");

if(loginUser==null){
	response.sendRedirect("login.jsp");
}


%>