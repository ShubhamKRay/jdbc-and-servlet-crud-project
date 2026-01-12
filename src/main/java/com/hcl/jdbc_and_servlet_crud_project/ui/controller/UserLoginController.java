package com.hcl.jdbc_and_servlet_crud_project.ui.controller;

import java.io.IOException;

import com.hcl.jdbc_and_servlet_crud_project.dao.UserDao;
import com.hcl.jdbc_and_servlet_crud_project.dto.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(value = "/UserLogin")
public class UserLoginController extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserDao userDao = new UserDao();

		String email = req.getParameter("email");
		String password = req.getParameter("password");

		User user = userDao.getUserByEmailDao(email);

		if (user != null) {

			if (password.equals(user.getPassword())) {

				HttpSession httpSession = req.getSession();
				httpSession.setAttribute("userSession", user.getEmail());

				resp.sendRedirect("display-product.jsp");

			} else {
				System.out.println("password is incorrect");
				resp.sendRedirect("user-login.jsp");
			}

		} else {
			System.out.println("email is incorrect");
			resp.sendRedirect("user-login.jsp");
		}
	}
}
