package com.ems.model;

public class User {
	Integer	empId = null;
	String 	username;
	String 	password;
	String 	role;
	
	public Integer getEmpId() {
		return empId;
	}
	public void setEmpId(Integer id) {
		this.empId = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return username;
	}
	public void setPassword(String username) {
		this.username = username;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
}
