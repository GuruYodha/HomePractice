<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>

<!DOCTYPE html>
<html>
<head>
<title>Register</title>

<style>
body {
	font-family: Arial;
	background: #f2f2f2;
}

.container {
	width: 350px;
	margin: 120px auto;
	background: white;
	padding: 30px;
	border-radius: 5px;
	box-shadow: 0px 0px 10px #ccc;
}

.fieldError {
	color: red;
	font-size: 13px;
}
</style>

</head>
<body>

	<div class="container">

		<h2>Register</h2>

		<s:form action="register" method="post">
			
    Full Name:
    <br>
    <s:textfield name="fullName" />
			<s:fielderror fieldName="fullName" cssClass="fieldError" />

			
    Username:
    <br>
    <s:textfield name="username" />
			<s:fielderror fieldName="username" cssClass="fieldError" />

			
    Password:
    <br>
    <s:password name="password" />
			<s:fielderror fieldName="password" cssClass="fieldError" />

			
    Confirm Password:
    <br>
    <s:password name="confirmPassword" />
			<s:fielderror fieldName="confirmPassword" cssClass="fieldError" />

			<br>
			<br>
			<s:submit value="Register" />

		</s:form>

		<br> <a href="login.jsp">Back to Login</a>

	</div>

</body>
</html>