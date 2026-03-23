<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>

<!DOCTYPE html>
<html>
<head>
<title>Adjuster Dashboard</title>
</head>
<body>
	<h2>Welcome Adjuster</h2>
	<p>
		Logged in as: <b><s:property value="#session.user.username" /></b>
	</p>
	<p>
		Role: <b><s:property value="#session.role" /></b>
	</p>
	<br>
	
</body>
</html>