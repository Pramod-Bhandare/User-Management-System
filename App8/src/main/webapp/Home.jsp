<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="com.pack1.UserBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<center>
<h1>
<%
UserBean ub = (UserBean)application.getAttribute("UserBean");
out.println("Welcome : "+ub.getU_name()+"!!!!<br><br>");
%>
<a href ="view">View Profile </a><br><br>
<a href ="edit">Edit Profile </a><br><br>
<a href ="logout">Logout Profile </a><br><br>
</h1>
</center>
</body>
</html>