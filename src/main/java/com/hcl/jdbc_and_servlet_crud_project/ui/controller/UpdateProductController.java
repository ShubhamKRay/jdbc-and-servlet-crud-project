package com.hcl.jdbc_and_servlet_crud_project.ui.controller;

import java.io.IOException;
import java.time.LocalDate;

import com.hcl.jdbc_and_servlet_crud_project.dao.ProductDao;
import com.hcl.jdbc_and_servlet_crud_project.dto.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(value = "/productUpdate")
public class UpdateProductController extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		System.out.println("update dopost method...");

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

		boolean b = productDao.updateProductDetails(product);

		if (b) {
			System.out.println("data updated");
			req.getRequestDispatcher("display-product.jsp").forward(req, resp);
		} else {
			System.out.println("something went wrong");
		}
	}
}
