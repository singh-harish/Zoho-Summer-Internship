package Master;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class contactDB {
	
	private static String dbUrl = "jdbc:mysql://localhost:3306/contacts";
	private static String uname = "root";
	private static String pass = "";
	private static String dbDriver = "com.mysql.cj.jdbc.Driver";
	
	public static void loadDriver(String dbDriver) {
		try {
			Class.forName(dbDriver);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public static Connection getConnection() {
		Connection conn = null;
		try {
			conn = DriverManager.getConnection(dbUrl,uname,pass);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return conn;
	}
	
	public static void pushToDB(String name, String mail, String mobile) {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "insert into data(name, mail, mobile) values (?, ?, ?)";
		PreparedStatement ps;
		
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, name);
			ps.setString(2, mail);
			ps.setString(3, mobile);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}
	
	public static ResultSet getResultSet() {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "select * from data";
		PreparedStatement ps;
		ResultSet rs= null;
		try {
			ps = conn.prepareStatement(sql);
			rs= ps.executeQuery();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return rs;
	}
}
