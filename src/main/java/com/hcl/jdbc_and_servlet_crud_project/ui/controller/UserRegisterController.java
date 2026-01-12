package com.hcl.jdbc_and_servlet_crud_project.ui.controller;

import java.io.IOException;

import com.hcl.jdbc_and_servlet_crud_project.dao.UserDao;
import com.hcl.jdbc_and_servlet_crud_project.dto.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(value = "/UserRegister")
public class UserRegisterController extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserDao userDao = new UserDao();

		int id = Integer.parseInt(req.getParameter("id"));
		String email = req.getParameter("email");
		String password = req.getParameter("password");

		User user = new User(id, email, password);
		userDao.saveUserDao(user);

		resp.sendRedirect("user-login.jsp");
	}
}
