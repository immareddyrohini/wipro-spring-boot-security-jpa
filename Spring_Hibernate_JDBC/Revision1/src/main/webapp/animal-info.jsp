<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Animal Information</title>
</head>
<body>
<h2>Animal Information</h2>
<table border="1" >
<tr>
<th>Name</th>
<td><%=request.getAttribute("name") %></td>
</tr>

<tr>
<th>Age</th>
<td><%=request.getAttribute("age") %></td>
</tr>

<tr>
<th>Color</th>
<td><%=request.getAttribute("color") %></td>
</tr>
</table>
</body>
</html>