package com.ems.servlet;

import java.io.IOException;

import com.ems.dao.UserDAO;
import com.ems.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		username = username.trim();
		
		UserDAO dao = new UserDAO();
		User user = dao.authenticate(username, password);
		
		if (user != null) {
			HttpSession session = request.getSession();
			session.setAttribute("user", user);
			
			if (user.getRole().toString().equals("ADMIN")) {
				response.sendRedirect(request.getContextPath() + "/admin/dashboard");
			}
			else {
				response.sendRedirect(request.getContextPath() + "/employee/profile");
			}
		} else {
			request.setAttribute("error", "Invalid username or password.");
			request.getRequestDispatcher("/login.jsp").forward(request, response);
		}
	}
}
