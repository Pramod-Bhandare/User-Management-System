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
%>

<form action ="update" method ="post">
First Name <input type ="text" name ="f_name" value ="<%= ub.getU_fname() %>"><br><br>
Last Name <input type ="text" name ="l_name" value ="<%= ub.getU_lname() %>"><br><br>
Mail ID <input type ="text" name ="mail_id" value ="<%= ub.getU_email() %>"><br><br>
Phone Number <input type ="text" name ="phn_no" value ="<%= ub.getU_phone() %>"><br><br>
<input type="submit" value="update"> 
</form>
</h1>
</center>
</body>
</html>