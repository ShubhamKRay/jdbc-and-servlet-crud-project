package com.hcl.jdbc_and_servlet_crud_project.ui.controller;

import java.io.IOException;

import com.hcl.jdbc_and_servlet_crud_project.dao.ProductDao;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(value = "/delete")
public class DeleteProductController extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("delete controller");

		ProductDao productDao = new ProductDao();

		int id = Integer.parseInt(req.getParameter("id"));

		boolean b = productDao.deleteProductByIdDao(id);

		if (b) {

			RequestDispatcher dis = req.getRequestDispatcher("display-product.jsp");
			dis.forward(req, resp);

		}

		System.out.println("id = " + id);
	}
}
