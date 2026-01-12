<%@page import="jakarta.servlet.http.HttpSession"%>
<%@page import="com.hcl.jdbc_and_servlet_crud_project.dto.Product"%>
<%@page import="com.hcl.jdbc_and_servlet_crud_project.dao.ProductDao"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

	<%
	HttpSession httpSession = request.getSession();

	String userEmail = (String) httpSession.getAttribute("userSession");

	if (userEmail != null) {

		int id = Integer.parseInt(request.getParameter("id"));

		Product product = new ProductDao().getProductByIdDao(id);
	%>


	<h5>Update-Your-Product-Details...</h5>
	<form action="productUpdate" method="post">

		<label>ProductId:</label><br> <input type="text" name="id"
			value="<%=product.getId()%>"><br> <label>ProductName:</label><br>
		<input type="text" name="name" value="<%=product.getName()%>"><br>
		<label>ProductColor:</label><br> <input type="text" name="color"
			value="<%=product.getColor()%>"><br> <label>ProductPrice:</label><br>
		<input type="text" name="price" value="<%=product.getPrice()%>"><br>
		<label>ProductMfd:</label><br> <input type="date" name="mfd"
			value="<%=product.getMfd()%>"><br> <label>ProductExpd:</label><br>
		<input type="date" name="expd" value="<%=product.getExpd()%>"><br>

		<input type="submit" value="update">

	</form>

	<%
	} else {
	%>
	<%
	response.sendRedirect("user-login.jsp");
	%>
	<%
	}
	%>
</body>
</html>