<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>

<!DOCTYPE html>
<html>
<head>
<title>Customer Dashboard</title>
</head>
<body>

    <h2>Welcome !</h2>

    <p>
        Logged in as: <b><s:property value="#session.user.username" /></b>
    </p>

    <p>
        Role: <b><s:property value="#session.role" /></b>
    </p>

    <hr>

   
    <h3>Customer Options</h3>

    <ul>
        <li><a href="viewCourses">View Courses</a></li>
    </ul>

    <br>

    <!-- Logout -->
    <s:form action="logout" method="post">
        <s:submit value="Logout"/>
    </s:form>

</body>
</html>