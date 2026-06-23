package util;

import java.sql.Connection;

import java.sql.DriverManager;

public class DBCollection {
	
	private static Connection con;
	private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	private static final String URL = "jdbc:mysql://localhost:{Your Localhost number}/login";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "root";
	
	public static Connection getConncetion() {
		try {
			Class.forName(DRIVER);
			con = DriverManager.getConnection(URL, USERNAME,PASSWORD);	
		}catch(Exception e) {
			e.printStackTrace();
		}
		return con;
	}
}
