<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Animal</title>
</head>
<body>
<h3>Enter the Animal Details</h3>
<form action="add-animal" method="post">

<div>
<label>Name</label>
<input type="text" name="name" required/>
</div>
<br>
<div>
<label>Age</label>
<input type="number" name="age" required/>
</div>
<br>
<div>
<label>Color</label>
<select  name="color" required>
<option>Select</option>
<option>Violet</option>
<option>Blue</option>
<option>Green</option>
<option>Yellow</option>
<option>Orange</option>
<option>Red</option>
<option>Pink</option>
<option>Purple</option>
<option>SkyBlue</option>
</select>
</div>
<br>
<button type="submit">Add Animal</button>
</form>
</body>
</html>