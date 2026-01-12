<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<form action="UserLogin" method="post">
		Email: <input type="email" name="email" required><br> <br>
		Password: <input type="password" name="password" required><br>
		<br> <input type="submit" value="Login">
	</form>

	<p style="color: red;">${error}</p>

	<a href="user-register.jsp">Register</a>
</body>
</html>