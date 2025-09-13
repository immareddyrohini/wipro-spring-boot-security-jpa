<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>
</head>
<body>
 <h2>Login into my secure application</h2>
 
 <form action="login-verify.jsp" method="post">
 <label>username</label>
 <input type="text" name="username" required/>
 <br>
 <label>password</label>
 <input type="password" name="password" required/>
 <br>
 <button type="submit">Login</button>
 </form>
</body>
</html>