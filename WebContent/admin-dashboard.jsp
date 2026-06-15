<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>
<link rel="stylesheet" href="../table.css">
</head>
<body>

	<%
		response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1
		response.setHeader("Pragma", "no-cache"); // HTTP 1.0
		response.setHeader("Expires", "0"); // Proxies
	%>

	<c:url var="addUrl" value="/admin/add-employee" />
	<c:url var="editUrl" value="/admin/edit-employee" />
	<c:url var="deleteUrl" value="/admin/delete-employee" />
	<c:url var="sortUrl" value="/admin/dashboard" />
	<c:url var="logoutUrl" value="/logout" />
	
	<div class="header-container">
		<h1>ADMIN DASHBOARD</h1>
	</div>

	<div class="link-container">
		<a href="${addUrl}" class="green-btn">Add</a>
		<a href="${logoutUrl}" class="red-btn">Logout</a>
	</div>

	<div class="table-container">
	<table>
		<thead>
		<tr>
			<th>
				<a href="${sortUrl}?sort=emp_id&order=${sortBy=='emp_id' && order=='ASC' ? 'DESC' : 'ASC'}&page=1">
					ID ${sortBy=='emp_id' ? (order=='ASC' ? '▲' : '▼') : ''}
				</a>
			</th>
			<th>
				<a href="${sortUrl}?sort=name&order=${sortBy=='name' && order=='ASC' ? 'DESC' : 'ASC'}&page=1">
					Name ${sortBy=='name' ? (order=='ASC' ? '▲' : '▼') : ''}
				</a>
			</th>
			<th>
				<a href="${sortUrl}?sort=email&order=${sortBy=='email' && order=='ASC' ? 'DESC' : 'ASC'}&page=1">
					Email ${sortBy=='email' ? (order=='ASC' ? '▲' : '▼') : ''}
				</a>
			</th>
			<th>
				<a href="${sortUrl}?sort=department&order=${sortBy=='department' && order=='ASC' ? 'DESC' : 'ASC'}&page=1">
					Department ${sortBy=='department' ? (order=='ASC' ? '▲' : '▼') : ''}
				</a>
			</th>
			<th>
				<a href="${sortUrl}?sort=salary&order=${sortBy=='salary' && order=='ASC' ? 'DESC' : 'ASC'}&page=1">
					Salary ${sortBy=='salary' ? (order=='ASC' ? '▲' : '▼') : ''}
				</a>
			</th>
			<th>
				<a href="${sortUrl}?sort=phone&order=${sortBy=='phone' && order=='ASC' ? 'DESC' : 'ASC'}&page=1">
					Phone ${sortBy=='phone' ? (order=='ASC' ? '▲' : '▼') : ''}
				</a>
			</th>
			<th>
				<a href="${sortUrl}?sort=joined_date&order=${sortBy=='joined_date' && order=='ASC' ? 'DESC' : 'ASC'}&page=1">
					Joined On ${sortBy=='joined_date' ? (order=='ASC' ? '▲' : '▼') : ''}
				</a>
			</th>
			<th>
			</th>
			<th>
			</th>
		</tr>
		</thead>
		<tbody>
		<c:forEach items="${employees}" var="emp">
			<tr>
				<td>${emp.id}</td>
				<td>${emp.name}</td>
				<td>${emp.email}</td>
				<td>${emp.department}</td>
				<td>${emp.salary}</td>
				<td>${emp.phone}</td>
				<td>${emp.date}</td>
				<td><a href="${editUrl}?id=${emp.id}&name=${emp.name}&email=${emp.email}&dept=${emp.department}&salary=${emp.salary}&phone=${emp.phone}" class="green-btn">Edit</a></td>
				<td><a href="${deleteUrl}?id=${emp.id}&name=${emp.name}&email=${emp.email}&dept=${emp.department}&salary=${emp.salary}&phone=${emp.phone}" class="red-btn">Delete</a></td>
			</tr>
		</c:forEach>
		</tbody>
	</table>
	</div>
	<br>
	
	<div class="form-controller">
	<c:if test="${currentPage > 1}">
  		<a href="?page=${currentPage-1}&sort=${sortBy}&order=${order}">← Prev</a>
	</c:if>
		<p>Page ${currentPage} of ${totalPages}</p>
	<c:if test="${currentPage < totalPages}">
  		<a href="?page=${currentPage+1}&sort=${sortBy}&order=${order}">Next →</a>
	</c:if>
	</div>
	
</body>
</html>