<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>

<!DOCTYPE html>
<html>
<head>
<title>Login</title>

<style>
body { font-family: Arial; background:#f2f2f2; }
.container {
    width:350px; margin:120px auto; background:white;
    padding:30px; border-radius:5px; box-shadow:0px 0px 10px #ccc;
}
.error { color:red; text-align:center; }
.fieldError { color:red; font-size:13px; }
</style>

</head>
<body>

<div class="container">

<h2>Login</h2>

<s:form action="login" method="post">

    <!-- 🔴 Action Error -->
    <s:actionerror cssClass="error"/>

    <!-- 🟡 Success message (after register) -->
    <s:actionmessage cssClass="success"/>

    Username:
    <s:textfield name="username"/>
    <s:fielderror fieldName="username" cssClass="fieldError"/>

    Password:
    <s:password name="password"/>
    <s:fielderror fieldName="password" cssClass="fieldError"/>

    <br><br>
    <s:submit value="Login"/>

</s:form>

<br>
<a href="register.jsp">New user? Register</a>

</div>

</body>
</html>