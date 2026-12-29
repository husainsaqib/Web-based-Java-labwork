<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>    
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>!!! Student Details list !!!</title>
</head>
<body>
<h2>-----Welcome to CDAC Registration System -----</h2>

<table>
<tr>
<td>StudentID</td>
<td>Name</td>
<td>Course</td>
</tr>
<c:forEach items="${studentlist}" var="stu">
<tr>
<td>${stu.studentId }</td>
<td>${stu.name }</td>
<td>${stu.course }</td>

<td><a href='searchitem/${stu.studentId }'>Edit</a>|
<a href='delitem/${stu.studentId }'>Delete</a>
</tr>
</c:forEach>

</table>
</body>
</html>