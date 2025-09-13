<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>display</title>
</head>
<body>
<%
String name =request.getParameter("Name");
String DOB =request.getParameter("DOB");
String number = request.getParameter("phoneNumber");
%>
Details:
<br>
Name:<%=name %>
<br>
DOB:<%=DOB %>
<br>
PhoneNumber:<%= number %>
</body>
</html>