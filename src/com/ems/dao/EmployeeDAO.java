package com.ems.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.ems.model.Employee;
import com.ems.util.DBUtil;


public class EmployeeDAO {
	
	String url = "jdbc:mysql://localhost:3306/college";
	String username = "root";
	String password = "root";
	
	Connection con = null;
	
	public EmployeeDAO() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(url, username, password);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public boolean addEmployee(Employee emp) {
		String query = 
				"INSERT INTO Employees(name, email, department, salary, phone, joined_date) values(?, ?, ?, ?, ?, current_date())";
		
		try {
			Connection con = DBUtil.getConnection();
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, emp.getName());
			ps.setString(2, emp.getEmail());
			ps.setString(3, emp.getDepartment());
			
			if (emp.getSalary().isNaN()) {
				ps.setNull(4, Types.DOUBLE);
			} else {
				ps.setDouble(4, emp.getSalary());
			}
			
			ps.setString(5, emp.getPhone());
			ps.execute();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		return true;
	}
	
	public Integer contains(Employee emp) {
		String query = "SELECT * FROM Employees WHERE email=?";
		
		Integer id = null;
		
		try {
			Connection con = DBUtil.getConnection();
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, emp.getEmail());
		
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				id = rs.getInt("emp_id");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return id;
	}
	
	public void updateEmployee(Employee emp) {
		String query = 
				"UPDATE Employees SET name=?, email=?, department=?, salary=?, phone=? WHERE emp_id=?";
		
		try {
			Connection con = DBUtil.getConnection();
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, emp.getName());
			ps.setString(2, emp.getEmail());
			ps.setString(3, emp.getDepartment());
			
			if (emp.getSalary().isNaN()) {
				ps.setNull(4, Types.DOUBLE);
			} else {
				ps.setDouble(4, emp.getSalary());
			}
			
			ps.setString(5, emp.getPhone());
			ps.setInt(6, emp.getId());
		
			ps.execute();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void removeEmployee(Employee emp) {
		String query = 
				"DELETE FROM Employees WHERE emp_id=?";
		
		try {
			Connection con = DBUtil.getConnection();
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, emp.getId());
		
			ps.execute();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public Employee getEmployee(int id) {
		Employee emp = null;
		
		String query = "SELECT * FROM Employees WHERE emp_id=?";
		
		try {
			Connection con = DBUtil.getConnection();
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, id);
		
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				emp = new Employee();
				emp.setId(rs.getInt("emp_id"));
				emp.setName(rs.getString("name"));
				emp.setEmail(rs.getString("email"));
				emp.setDepartment(rs.getString("department"));
				emp.setSalary(rs.getDouble("salary"));
				emp.setPhone(rs.getString("phone"));
				emp.setDate(rs.getDate("joined_date"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return emp;
	}
	
	public List<Employee> getEmployees(int offset, int limit, String sortBy, String order) {
		List<Employee> employees = new ArrayList<>();
		
		String query = 
				"SELECT * FROM Employees ORDER BY " + sortBy + " " + order + " LIMIT ? OFFSET ?";
		
		try {
			Connection con = DBUtil.getConnection();
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, limit);
			ps.setInt(2, offset);
		
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				Employee emp = new Employee();
				emp.setId(rs.getInt("emp_id"));
				emp.setName(rs.getString("name"));
				emp.setEmail(rs.getString("email"));
				emp.setDepartment(rs.getString("department"));
				emp.setSalary(rs.getDouble("salary"));
				emp.setPhone(rs.getString("phone"));
				emp.setDate(rs.getDate("joined_date"));
				employees.add(emp);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return employees;
	}
	
	public int getTotalCount() {
		String query = "SELECT COUNT(*) AS TotalRows FROM Employees";
		int count = 0;
		
		try {
			Connection con = DBUtil.getConnection();
			PreparedStatement ps = con.prepareStatement(query);
		
			ResultSet rs = ps.executeQuery(query);
			
			if (rs.next()) {
				count = rs.getInt("TotalRows");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return count;
	}
	
}
