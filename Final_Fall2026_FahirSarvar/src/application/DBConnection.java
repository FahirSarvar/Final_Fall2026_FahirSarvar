package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	private static final String URL = "jdbc:mysql://localhost:3306/dummy";
	private static final String USER = "root";
	
	
	private DBConnection() {
	}
		public static Connection getConnection() throws SQLException {
			
			String password = System.getenv("DB_PASSWORD");
			if (password == null || password.isBlank()) {
			    throw new SQLException("DB_PASSWORD environment variable is not set.");
			}
				
			try {
				Class.forName(DRIVER);
			} catch (ClassNotFoundException exception) {
				throw new SQLException("MySQL JDBC driver was not found.", exception);
			}
			return DriverManager.getConnection(URL,USER,password);
		}	

}
