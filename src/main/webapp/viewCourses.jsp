<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>

<h2>Course List</h2>

<s:if test="#session.role == 'ADMIN'">
    <a href="addCourse">Add Course</a>
</s:if>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Description</th>

        <s:if test="#session.role == 'ADMIN'">
            <th>Action</th>
        </s:if>

        <s:if test="#session.role == 'STUDENT'">
            <th>Enroll</th>
        </s:if>
    </tr>

    <s:iterator value="courseList">
        <tr>
            <td><s:property value="id"/></td>
            <td><s:property value="name"/></td>
            <td><s:property value="description"/></td>

            <!-- Admin -->
            <s:if test="#session.role == 'ADMIN'">
                <td>
                    <a href="editCourse?id=<s:property value='id'/>">Edit</a>
                </td>
            </s:if>

            <!-- Student -->
            <s:if test="#session.role == 'STUDENT'">
                <td>
                    <a href="enroll?courseId=<s:property value='id'/>">Enroll</a>
                </td>
            </s:if>
        </tr>
    </s:iterator>
</table>