package com.ibm.dbconnect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ProductsDBConnect {

	public static Connection initializeDB()
			throws SQLException, ClassNotFoundException, InstantiationException, IllegalAccessException {
		String dbDriver = "com.mysql.cj.jdbc.Driver";
		String dbName = "productsdb";
		String dbURL = "jdbc:mysql://localhost:3306/" + dbName;

		String dbUsername = "root";
		String dbPassword = "rootpwd";

		Class.forName(dbDriver);

		Connection conn = DriverManager.getConnection(dbURL, dbUsername, dbPassword);

		return conn;

	}
}
