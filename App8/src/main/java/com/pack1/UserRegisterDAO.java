package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserRegisterDAO {
public int insert_NewUserRecord(UserBean ub) {
	int rowCount = 0;
	try {
		Connection con = DBConnect.connect();
		PreparedStatement psmt = con.prepareStatement("INSERT INTO REGISTRATION VALUES(?, ?, ?, ?, ?, ?)");
		psmt.setString(1, ub.getU_name());
		psmt.setString(2,ub.getU_pwd());
		psmt.setString(3,ub.getU_fname());
		psmt.setString(4,ub.getU_lname());
		psmt.setString(5,ub.getU_email());
		psmt.setString(6,ub.getU_phone());
		rowCount = psmt.executeUpdate();
		
	}catch(Exception e) {
		e.printStackTrace();
	}
	return rowCount;
}
}
