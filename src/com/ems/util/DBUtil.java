package com.ems.util;

import java.sql.*;

public class DBUtil {
	private static String URL = "jdbc:mysql://localhost:3306/ems_db";
	private static String USER = "root";
	private static String PASS = "your_password";

	static {
		try { 
			Class.forName("com.mysql.cj.jdbc.Driver");
		}
		catch (ClassNotFoundException e) { 
			throw new RuntimeException(e); 
		}
	}

	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USER, PASS);
	}
}
