<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Product-Registartion</title>
</head>
<body>
	<h6>Product-Registration</h6>
	<form action="productRegister" method="get">

		<label>ProductId:</label><br> <input type="text"
			placeholder="enter product id" name="id"><br> <label>ProductName:</label><br>
		<input type="text" placeholder="enter product name" name="name"><br>
		<label>ProductColor:</label><br> <input type="text"
			placeholder="enter product color" name="color"><br> <label>ProductPrice:</label><br>
		<input type="text" placeholder="enter product price" name="price"><br>
		<label>ProductMfd:</label><br> <input type="date" name="mfd"><br>
		<label>ProductExpd:</label><br> <input type="date" name="expd"><br>

		<input type="submit" value="register">

	</form>
</body>
</html>