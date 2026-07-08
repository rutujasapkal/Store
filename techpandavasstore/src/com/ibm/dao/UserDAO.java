package com.ibm.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.ibm.dbconnect.UserDBConnect;
import com.ibm.model.User;

public class UserDAO {

	public User checkLogin(String email, String password)
			throws Exception, InstantiationException, IllegalAccessException, SQLException {
		User user = null;
		Connection con = UserDBConnect.initializeDB();
		String sql = "SELECT * FROM users WHERE email = ? and password = ?";
		PreparedStatement statement = con.prepareStatement(sql);
		statement.setString(1, email);
		statement.setString(2, password);
		ResultSet result = statement.executeQuery();
		
		

		if (result.next()) {
			int uid = result.getInt("UserID");
			String fname = result.getString("firstname");
			String lname = result.getString("lastname");
			String contactno = result.getString("contactno");
			
			user = new User(uid, fname, lname, email, password, contactno);
			
		}

		con.close();

		return user;
	}

	public User getAccount(int id) throws ClassNotFoundException, InstantiationException, IllegalAccessException, SQLException {
		User user = null;

		String sql = "select * from Users where UserID='" + id + "'";

		Connection con = UserDBConnect.initializeDB();
		PreparedStatement ps = con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();

		if (rs.next()) {
			//user = new User(id, sql, sql, sql, sql, sql);
			user.setFirstname(rs.getString("firstname"));
			user.setLastname(rs.getString("lastname"));
			user.setEmail(rs.getString("email"));
			user.setContactno(rs.getString("contactno"));
			user.setRentalProductID(rs.getString("RentalProductID"));
			user.setProductID(rs.getString("RentalProductID"));
		}

		con.close();
		return user;

	}
}
