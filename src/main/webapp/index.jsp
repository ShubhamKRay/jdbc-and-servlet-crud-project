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
	<h3>Welcome To Servlet API</h3>

	<%
	int a = 690;

	out.println(a);
	System.out.println(a);

	ProductDao productDao = new ProductDao();

	Product product = productDao.getProductByIdDao(a);

	System.out.print(product.getMfd());
	%>

	<h3><%=a%></h3>

	<%
	for (int i = 1; i <= 8; i++) {
	%>

	<h3 style="color: teal;"><%=i%></h3>

	<%
	}
	%>

	<%!public int getFactorialNumber(int a) {

		int fact = 1;

		for (int i = 1; i <= a; i++) {

			fact = fact * i;
		}

		return fact;
	}%>

	<p><%=getFactorialNumber(4)%></p>

</body>
</html>