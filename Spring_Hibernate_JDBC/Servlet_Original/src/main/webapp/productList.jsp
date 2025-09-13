<%@page import="java.sql.ResultSet"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Product List</title>
</head>
<body>
<%
ResultSet rs = (ResultSet) request.getAttribute("resultset");
%>

<table border="1" cellpadding="10">
  <thead>
  <tr>
  <th>ID</th>
  <th>name</th>
  <th>price</th>
  <th>disocunt</th>
  <th>unit</th>
  
  </tr>
  </thead>
  <tbody>
    <%
    while(rs.next()){
     %>
       <tr>
       <td><%=rs.getInt("id") %></td>
       <td><%=rs.getString("name") %></td>
       <td><%=rs.getDouble("price")%></td>
       <td><%=rs.getDouble("discount")%></td>
       <td><%=rs.getDouble("unit")%></td>
      
    
      
       </tr>
     <%
    }
    %>
  </tbody>
</table>
</body>
</html>