<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Printing data from the servlet</title>
</head>
<body>
   Name   : <%= request.getAttribute("name") %>
   <br>
   Age    : <%= request.getAttribute("age") %>
   <br>
   Mobile : <%= request.getAttribute("mobile") %>
   <br>
   Email  : <%= request.getAttribute("email") %>
   
</body>
</html>