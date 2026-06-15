package com.ems.servlet;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import com.ems.dao.EmployeeDAO;
import com.ems.dao.UserDAO;
import com.ems.model.Employee;
import com.ems.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// admin: mambo
// Rajat Mondal: morawareta

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {
	
	private static final int PAGE_SIZE = 10;
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		int page = 1;
		String pageParam = request.getParameter("page");
		if (pageParam != null) page = Integer.parseInt(pageParam);
		
		String sortBy = request.getParameter("sort");
		List<String> allowed = Arrays.asList("emp_id", "name", "email", "department", "salary", "phone", "joined_date");
		if (sortBy == null || !allowed.contains(sortBy)) sortBy = "emp_id";
		
		String order = request.getParameter("order");
		if (order == null) order = "DESC";
		order = order.equalsIgnoreCase("DESC") ? "DESC" : "ASC";
		
		int offset = (page - 1) * PAGE_SIZE;
		
		EmployeeDAO dao = new EmployeeDAO();
		List<Employee> employees = dao.getEmployees(offset, PAGE_SIZE, sortBy, order);
		int totalCount  = dao.getTotalCount();
        int totalPages  = (int) Math.ceil((double) totalCount / PAGE_SIZE);
		
		request.setAttribute("employees", 	employees);
		request.setAttribute("currentPage", page);
		request.setAttribute("totalPages",  totalPages);
		request.setAttribute("sortBy",      sortBy);
		request.setAttribute("order",       order);
		request.getRequestDispatcher("/admin-dashboard.jsp").forward(request, response);
	}
}
