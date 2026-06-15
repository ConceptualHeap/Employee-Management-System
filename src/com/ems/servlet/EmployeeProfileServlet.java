package com.ems.servlet;

import java.io.IOException;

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

@WebServlet("/employee/profile")
public class EmployeeProfileServlet extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		HttpSession session = request.getSession();
		User user = (User) session.getAttribute("user");
		
		EmployeeDAO dao = new EmployeeDAO();
		Employee emp = dao.getEmployee(user.getEmpId());
		
		request.setAttribute("employee", emp);
		request.setAttribute("id", emp.getId());
		request.setAttribute("name", emp.getName());
		request.setAttribute("email", emp.getEmail());
		request.setAttribute("dept", emp.getDepartment() == null ? "N/A" : emp.getDepartment());
		request.setAttribute("salary", emp.getSalary());
		request.setAttribute("phone", emp.getPhone() == null ? "N/A" : emp.getPhone());
		request.setAttribute("join_date", emp.getDate());
		request.getRequestDispatcher("/employee-profile.jsp").forward(request, response);
	}
}