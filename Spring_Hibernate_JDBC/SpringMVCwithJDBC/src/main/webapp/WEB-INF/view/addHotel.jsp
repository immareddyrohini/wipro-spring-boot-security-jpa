<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Hotel</title>
</head>
<body>
<form action="savehotel" method="post">
<label>Hotel Name:</label>
<input type="text" name="name" required/>
<br>
<label>Hotel Address:</label>
<input type="text" name="address" required/>
<br>
<button type="submit">submit</button>
</form>
</body>
</html>