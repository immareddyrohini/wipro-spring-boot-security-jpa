<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student add form</title>
</head>
<body>
<form action="${pageContext.request.contextPath}/student/save" method="POST">
Name:<input type="text" name="name" required/>
Age:<input type="number" name="age" required/>
<button type="submit">submit</button>
</form>
</body>
</html>