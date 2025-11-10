package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateProfileDAO {
public int updateData(UserBean ub) {
	int rowCount = 0;
	try {
		Connection con = DBConnect.connect();
		PreparedStatement psmt = con.prepareStatement("UPDATE REGISTRATION SET FIRSTNAME =? , LASTNAME =? , MAILID =?, PHONE =? WHERE USERNAME = ?");
		psmt.setString(1, ub.getU_fname());
		psmt.setString(2, ub.getU_lname());
		psmt.setString(3, ub.getU_email());
		psmt.setString(4, ub.getU_phone());
		psmt.setString(5, ub.getU_name());
		rowCount = psmt.executeUpdate();
	}catch(Exception e) {
		e.printStackTrace();
	}
	return rowCount;
	
}
}
