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

@WebServlet("/admin/edit-employee")
public class EditEmployeeServlet extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		String idParam		= request.getParameter("id");
		String name 		= request.getParameter("name");
		String email		= request.getParameter("email");
		String department 	= request.getParameter("dept");
		String salaryParam	= request.getParameter("salary");
		String phone 		= request.getParameter("phone");
		String submit		= request.getParameter("edit");
		
		Integer id			= Integer.parseInt(idParam);
		name 				= name.trim();
		email 				= email.trim();
		department 			= department.trim().isEmpty() ? null : department.trim();
		Double salary 		= salaryParam.trim().isEmpty() ? Double.NaN : Double.parseDouble(salaryParam.trim());
		phone 				= phone.trim().isEmpty() ? null : phone.trim();
		
		boolean valid = true;
		String errormsg = new String();
		
		EmployeeDAO edao = new EmployeeDAO();
		UserDAO udao = new UserDAO();
		
		Employee emp = new Employee();
		emp.setId(id);
		emp.setName(name);
		emp.setEmail(email);
		emp.setDepartment(department);
		emp.setSalary(salary);
		emp.setPhone(phone);
		
		User user = new User();
		user.setEmpId(id);
		user.setUsername(email);
		user.setPassword(email);
		user.setRole("EMPLOYEE");
		
		if (submit == null) {
			request.setAttribute("emp", emp);
			request.getRequestDispatcher("/edit-employee.jsp").forward(request, response);
			return;
		}
		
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
		else if (edao.contains(emp) != null && !edao.getEmployee(id).getEmail().equals(email)) {
			valid = false;
			errormsg = "Email already exist.";
		}
		
		if (!valid) {
			request.setAttribute("error", errormsg);
			request.setAttribute("emp", emp);
			request.getRequestDispatcher("/edit-employee.jsp").forward(request, response);
			return;
		}
		
		edao.updateEmployee(emp);
		udao.updateUser(user);
		
		String subject = "Your Employee Profile Has Been Updated";

		String body = 
			"Dear " + emp.getName() + ",\n\n"
		    + "This is to inform you that your employee profile has been updated "
		    + "in our system by the HR Administrator.\n\n"
		    + "Updated Details:\n"
		    + "- Name: "       + emp.getName()       + "\n"
		    + "- Department: " + emp.getDepartment() + "\n"
		    + "- Salary: ₹"   + emp.getSalary()     + "\n"
		    + "- Phone: "      + emp.getPhone()      + "\n\n"
		    + "If you did not expect these changes, please contact HR immediately.\n\n"
		    + "Regards,\nHR Admin";

		EmailSender.sendEmail(emp.getEmail(), subject, body);
		
		response.sendRedirect(request.getContextPath() + "/admin/dashboard");
	}
}
