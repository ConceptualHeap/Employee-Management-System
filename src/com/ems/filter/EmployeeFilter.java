package com.ems.filter;

import java.io.IOException;
import java.io.PrintWriter;

import com.ems.model.User;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter(urlPatterns = {"/employee/*"})
public class EmployeeFilter implements Filter {

	@Override
	public void doFilter(ServletRequest arg0, ServletResponse arg1, FilterChain chain) throws IOException, ServletException {
		HttpServletRequest req = (HttpServletRequest) arg0;
		HttpServletResponse res = (HttpServletResponse) arg1;
		
		HttpSession session = req.getSession();
		User user = (User) session.getAttribute("user");
		
		if (user == null) {
			res.sendRedirect(req.getContextPath() + "/login.jsp");
		}
		else if (!user.getRole().equals("EMPLOYEE")) {
			res.sendRedirect(req.getContextPath() + "/login.jsp");
		}
		else {
			chain.doFilter(arg0, arg1);
		}
	}

}
