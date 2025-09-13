<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Product Details</title>
</head>
<body>
<h3>Edit the product information</h3>

<form action="product-update" method="get">
<div>
<label>Id</label>
<input type="text" name = "id" value="<%= request.getAttribute("id") %>" required readonly/>
</div>
   <div>
<label>Name</label>
<input type="text" name = "name" value="<%= request.getAttribute("name") %>" required/>
</div>
<div>
<label>Price</label>
<input type="number" name = "price" value="<%= request.getAttribute("price") %>" required/>
</div>
<div>
<label>Discount Amount</label>
<input type="number" name = "discount" value="<%= request.getAttribute("discount") %>" required/>
</div>
<div>
<label>Unit</label>
<input type="number" name = "unit" value="<%= request.getAttribute("unit") %>" required/>
</div>
<div>
<button type="submit">Update</button>
</div>
</form>
</body>
</html>