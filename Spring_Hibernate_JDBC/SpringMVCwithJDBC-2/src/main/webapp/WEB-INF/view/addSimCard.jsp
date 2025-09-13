<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add SimCard</title>
</head>
<body>
<h3>Insert Sim Card Details</h3>
<form action="savesim" method="POST">
<label>Company Name</label>
<input type="text" name="company" required/>
<br>
<label>Plan Name</label>
<input type="text" name="planName" required/>
<br>
<button type="submit">Save</button>
</form>
</body>
</html>