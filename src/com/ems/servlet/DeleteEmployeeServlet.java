package com.ems.servlet;

import java.io.IOException;

import com.ems.dao.EmployeeDAO;
import com.ems.dao.UserDAO;
import com.ems.model.Employee;
import com.ems.model.User;
import com.ems.util.EmailSender;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin/delete-employee")
public class DeleteEmployeeServlet extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		int id = Integer.parseInt(request.getParameter("id"));
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		
		EmployeeDAO edao = new EmployeeDAO();
		UserDAO udao = new UserDAO();
		
		Employee emp = new Employee();
		emp.setId(id);
		emp.setName(name);
		emp.setEmail(email);
		
		User user = new User();
		user.setUsername(email);
		user.setPassword(email);
		user.setEmpId(id);
		
		edao.removeEmployee(emp);
		udao.removeUser(user);
		
		String subject = "Your Employee Record Has Been Removed";

		String body = 
			"Dear " + emp.getName() + ",\n\n"
			+ "This is to formally notify you that your employee record "
			+ "has been removed from our system effective immediately.\n\n"
			+ "If you believe this was done in error, please contact "
			+ "the HR department as soon as possible.\n\n"
			+ "We wish you all the best in your future endeavours.\n\n"
			+ "Regards,\nHR Admin";

		EmailSender.sendEmail(emp.getEmail(), subject, body);
		
		response.sendRedirect(request.getContextPath() + "/admin/dashboard");
	}
}
