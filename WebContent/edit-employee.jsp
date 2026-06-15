<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Employee</title>
<link rel="stylesheet" href="../style.css">
</head>
<body>
	<%
		response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1
		response.setHeader("Pragma", "no-cache"); // HTTP 1.0
		response.setHeader("Expires", "0"); // Proxies
	%>

	<div class="form-container">
		<form action="edit-employee">
			<h1>Edit Employee</h1>
			<div class="form-group">
				<label>ID </label>	
				<input type="number"	name="id"		value="${emp.id}"			readonly 		class="form-input" /><br>
			</div>
			<div class="form-group">
				<label>Name </label>	
				<input type="text" 		name="name" 	value="${emp.name}"			minlength="3" 	maxlength="64" 	required	class="form-input" /><br>
			</div>
			<div class="form-group">
				<label>Email </label>	
				<input type="email" 	name="email" 	value="${emp.email}"		maxlength="64" 	required		class="form-input" /><br>
			</div>
			<div class="form-group">
				<label>Department </label>	
				<input type="text" 		name="dept"		value="${emp.department}"	minlength="2"	maxlength="64"	class="form-input" /><br>
			</div>
			<div class="form-group">
				<label>Salary </label>	
				<input type="number" 	name="salary"	value="${emp.salary}"		class="form-input" /><br>
			</div>
			<div class="form-group">
				<label>Phone </label>	
				<input type="text" 		name="phone"	value="${emp.phone}"		maxlength="16"	class="form-input" /><br>
			</div>
			<div class="form-error">
			<%
				String error = (String) request.getAttribute("error");
				if (error != null) {
					out.println(error + "<br>");
				}
			%>
			</div>
			<div class="form-btn-group">
				<input type="submit" 	name="edit"		value="submit"	class="form-btn" />
			</div>
		</form>
	</div>
</body>
</html>