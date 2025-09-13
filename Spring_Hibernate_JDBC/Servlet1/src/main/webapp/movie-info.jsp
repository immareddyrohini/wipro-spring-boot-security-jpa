<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Movie Details</title>
</head>
<body>
  <table border="1">

     <tr>
      <th>Name</th>
      <td> <%=request.getAttribute("name") %> </td>
    </tr>
    
     <tr>
      <th>Budget</th>
      <td> <%=request.getAttribute("budget") + " crores" %></td>
    </tr>
    
     <tr>
      <th>Length</th>
      <td> <%=request.getAttribute("length") +" hours"%></td>
    </tr>
    
  </table>
</body>
</html>