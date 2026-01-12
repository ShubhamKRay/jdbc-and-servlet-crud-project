<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<h2>Register</h2>

	<form action="UserRegister" method="post">
		ID: <input type="number" name="id" required><br> <br>
		Email: <input type="email" name="email" required><br> <br>
		Password: <input type="password" name="password" required><br>
		<br> <input type="submit" value="Register">
	</form>

	if already registered
	<a href="user-login.jsp">Login</a>
</body>
</html>