<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <!-- Add Tag Library -->

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Hotel List</title>
</head>
<body>
<c:forEach var="temp" items="${hotel}">

Name: ${temp.name }
<br></br>
Address : ${temp.address }
<hr></hr>


</c:forEach>
</body>
</html>