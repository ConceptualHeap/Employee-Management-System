<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Profile</title>
<link rel="stylesheet" href="../profile.css">
</head>
<body>
	<%
		response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1
		response.setHeader("Pragma", "no-cache"); // HTTP 1.0
		response.setHeader("Expires", "0"); // Proxies
	%>
	
	<c:url var="logoutUrl" value="/logout" />
	
	<div class="profile-container">
		<div class="card-container">
			<div class="card-details">
				<p>ID</p>
				<p>${id}</p>
			</div>
			<div class="card-details">
				<p>Name</p>
				<p>${name}</p>
			</div>
			<div class="card-details">
				<p>Email</p>
				<p>${email}</p>
			</div>
			<div class="card-details">
				<p>Department</p>
				<p>${dept}</p>
			</div>
			<div class="card-details">
				<p>Salary</p>
				<p>${salary}</p>
			</div>
			<div class="card-details">
				<p>Phone no.</p>
				<p>${phone}</p>
			</div>
			<div class="card-details">
				<p>Joined on</p>
				<p>${join_date}</p>
			</div>
		</div>
	
		<div class=link-container>
			<a href="${logoutUrl}">Logout</a>
		</div>
	</div>
</body>
</html>