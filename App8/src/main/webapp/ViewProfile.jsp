<%@page import="com.pack1.UserBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
String fn = (String)request.getAttribute("fname");
out.println("This Sessions Belongs to "+fn+"<br><br>");

String pwd = ub.getU_pwd();
String confidentialpwd = pwd.substring(0, 1)+"*****"+pwd.substring(pwd.length()-1);
out.println(ub.getU_name()+" "+confidentialpwd+" "+ub.getU_fname()+" "+ub.getU_lname()+" "+ub.getU_email()+" "+ub.getU_phone()+"<br><br>");


%>
<a href ="edit">Edit Profile </a><br><br>
<a href ="logout">Logout Profile </a><br><br>
</h1>
</center>
</body>
</html>