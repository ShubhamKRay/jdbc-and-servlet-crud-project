<%@page import="com.hcl.jdbc_and_servlet_crud_project.dto.Product"%>
<%@page import="java.util.List"%>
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
		List<Product> products=new ProductDao().getAllProductDetailsDao();
	%>
		
		<h3>total product = <%=products.size()%></h3>
		
		<a href="product-register.jsp">Add-Product:</a><br>
		
		<table border="2">
			<tr>
				<th>ID</th>
				<th>NAME</th>
				<th>COLOR</th>
				<th>PRICE</th>
				<th>MFD</th>
				<th>EXPD</th>
				<th colspan="2">ACTION</th>
			</tr>
			
			<%for(Product product:products){ %>
			
			<tr>
			
				<td><%=product.getId()%></td>
				<td><%=product.getName()%></td>
				<td><%=product.getColor()%></td>
				<td><%=product.getPrice()%></td>
				<td><%=product.getMfd()%></td>
				<td><%=product.getExpd()%></td>
				<td><a href="update-product.jsp?id=<%=product.getId()%>">EDIT</a></td>
				<td><a href="delete?id=<%=product.getId()%>">DELETE</a></td>
				
			</tr>
			
		<%} %>
		</table>
</body>
</html>