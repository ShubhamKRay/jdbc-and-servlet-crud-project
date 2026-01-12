package com.hcl.jdbc_and_servlet_crud_project.ui.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

import com.hcl.jdbc_and_servlet_crud_project.dao.ProductDao;
import com.hcl.jdbc_and_servlet_crud_project.dto.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings({ "unused", "serial" })
public class RegisterProductController extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		ProductDao productDao = new ProductDao();

		int id = Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		String color = req.getParameter("color");
		double price = Double.parseDouble(req.getParameter("price"));
		LocalDate mfd = LocalDate.parse(req.getParameter("mfd"));
		LocalDate expd = LocalDate.parse(req.getParameter("expd"));

		Product product = new Product();

		product.setId(id);
		product.setName(name);
		product.setColor(color);
		product.setPrice(price);
		product.setMfd(mfd);
		product.setExpd(expd);

		Product product2 = productDao.saveProductDao(product);

		PrintWriter printWriter = resp.getWriter();

		if (product2 != null) {
			printWriter.write("<html><body><h3 style='color:green;'>Data Saved!!!</h3></body></html>");
			System.out.println("Data-Saved!!!!!!!!!!!");
			req.getRequestDispatcher("display-product.jsp").include(req, resp);
		} else {
			printWriter.write("<html><body><h3 style='color:red;'>Something-went wrong</h3></body></html>");
			System.out.println("Something-Went-Wrong!!!!!!!!!!!!!!!");
			req.getRequestDispatcher("product-register.jsp").forward(req, resp);
		}
	}
}
