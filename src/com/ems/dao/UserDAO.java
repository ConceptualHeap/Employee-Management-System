package com.ems.dao;

import java.sql.*;

import com.ems.model.User;
import com.ems.util.DBUtil;

public class UserDAO {
	
	public User authenticate(String username, String password) {
		
		String query = "select * from Users where username=? and password=sha2(?,256)";
		User user = null;
		
		try {
			Connection con = DBUtil.getConnection();
			
			PreparedStatement st = con.prepareStatement(query);
			st.setString(1, username);
			st.setString(2, password);
			
			ResultSet rs = st.executeQuery();
			if (rs.next()) {
				user = new User();
				user.setEmpId(rs.getInt("emp_id"));
				user.setUsername(rs.getString("username"));
				user.setRole(rs.getString("role"));
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		return user;
	}
	
	public void addUser(User user) {
		String query = 
				"INSERT INTO Users (username, password, role, emp_id) VALUES (?, sha2(?,256), ?, ?)";
		
		try {
			Connection con = DBUtil.getConnection();
			
			PreparedStatement st = con.prepareStatement(query);
			st.setString(1, user.getUsername());
			st.setString(2, user.getPassword());
			st.setString(3, user.getRole());
			st.setInt(4, user.getEmpId());
			
			st.execute();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void updateUser(User user) {
		String query = 
				"UPDATE Users SET username=?, password=sha2(?, 256) WHERE emp_id=?";
		
		try {
			Connection con = DBUtil.getConnection();
			
			PreparedStatement st = con.prepareStatement(query);
			st.setString(1, user.getUsername());
			st.setString(2, user.getPassword());
			st.setInt(3, user.getEmpId());
			
			st.execute();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void removeUser(User user) {
		String query = "DELETE FROM Users WHERE username=?";
		
		try {
			Connection con = DBUtil.getConnection();
			
			PreparedStatement st = con.prepareStatement(query);
			st.setString(1, user.getUsername());
			
			st.execute();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}
