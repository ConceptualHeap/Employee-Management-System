<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
<link rel="stylesheet" href="style.css">
</head>
<body>
	<div class="form-container">
		<form action="login" method="post">
			<h1>Login</h1>
			<div class="form-group">
				<label>Username </label><br>
				<input type="text" name="username" class="form-input" required> <br>
			</div>
			<div class="form-group">
				<label>Password </label><br>
				<input type="password" name="password" class="form-input" required> <br>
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
				<input type="submit" value="Login" class="form-btn"> <br>
			</div>
		</form>
	</div>
</body>
</html>