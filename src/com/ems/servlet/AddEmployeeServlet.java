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

@WebServlet("/admin/add-employee")
public class AddEmployeeServlet extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		String name 		= request.getParameter("name");
		String email		= request.getParameter("email");
		String department 	= request.getParameter("dept");
		String salaryParam	= request.getParameter("salary");
		String phone 		= request.getParameter("phone");
		
		Double salary = Double.NaN;
		
		if (name == null || email == null) {
			request.getRequestDispatcher("/add-employee.jsp").forward(request, response);
			return;
		}
		
		name 		= name.trim();
		email 		= email.trim();
		department 	= department.trim().isEmpty() ? null : department.trim();
		salary 		= salaryParam.trim().isEmpty() ? Double.NaN : Double.parseDouble(salaryParam.trim());
		phone 		= phone.trim().isEmpty() ? null : phone.trim();

		boolean valid = true;
		String errormsg = new String();

		EmployeeDAO edao = new EmployeeDAO();
		UserDAO udao = new UserDAO();
		
		Employee emp = new Employee();
		emp.setName(name);
		emp.setEmail(email);
		emp.setDepartment(department);
		emp.setSalary(salary);
		emp.setPhone(phone);
		
		User user = new User();
		user.setUsername(email);
		user.setPassword(email);
		user.setRole("EMPLOYEE");
		
		if (name.length() < 3) {
			valid = false;
			errormsg = "Name must contain atleast 3 characters.";
		}
		else if (department != null && department.length() < 2) {
			valid = false;
			errormsg = "Department must contain atleast 2 characters.";
		}
		else if (phone != null && phone.length() < 3) {
			valid = false;
			errormsg = "Phone number must be atleast 3 digits.";
		}
		else if (edao.contains(emp) != null) {
			valid = false;
			errormsg = "Email already exist.";
		}
		
		if (!valid) {
			request.setAttribute("error", errormsg);
			request.getRequestDispatcher("/add-employee.jsp").forward(request, response);
			return;
		}

		edao.addEmployee(emp);
		user.setEmpId(edao.contains(emp));
		udao.addUser(user);
		
		String esubject = "Welcome to the Company!";
		String ebody = 
				"Dear " + emp.getName() + ",\n\n" +
		        "Your employee profile has been created.\n" +
		        "Department: " + emp.getDepartment() + "\n" +
		        "Salary: ₹" + emp.getSalary() + "\n\n" +
		        "Regards,\nHR Admin";
		
		EmailSender.sendEmail(
				emp.getEmail(), 
				esubject,
				ebody
		);
		
		response.sendRedirect(request.getContextPath() + "/admin/dashboard");
	}
}
