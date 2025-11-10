package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/reg")
public class UserRegistrationServlet extends HttpServlet{
	@Override
protected void doPost(HttpServletRequest req , HttpServletResponse res) throws ServletException , IOException {
	UserBean bean = new UserBean();
	bean.setU_name(req.getParameter("uname"));
	bean.setU_pwd(req.getParameter("upwd"));
	bean.setU_fname(req.getParameter("ufname"));
	bean.setU_lname(req.getParameter("ulname"));
	bean.setU_email(req.getParameter("uemail"));
	bean.setU_phone(req.getParameter("uphone"));
	
	UserRegisterDAO obj_dao = new UserRegisterDAO();
	int rowCount = obj_dao.insert_NewUserRecord(bean);
	if(rowCount == 0) {
		req.setAttribute("msg", "Data NOT inserted!!");
		req.getRequestDispatcher("Register.jsp").forward(req, res);;
	}else {
		req.setAttribute("msg", "User Recorded");
		req.getRequestDispatcher("Register.jsp").forward(req, res);
		
	}
}
}
