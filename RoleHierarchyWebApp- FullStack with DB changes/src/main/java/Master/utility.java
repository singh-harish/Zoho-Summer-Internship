package Master;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class utility {
	private static String dbUrl = "jdbc:mysql://localhost:3306/rolehierarchy";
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
	
	
	// Returns root role
	public static String getRootRole() throws SQLException {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "select * from roles where parent is null";
		PreparedStatement ps;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement(sql);
			rs= ps.executeQuery();
			rs.next();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		return rs.getString("role");
	}
	
	
	// Returns Id of role
	public static int getIdWithRole(String role) throws SQLException {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "select * from roles where role= (?)";
		PreparedStatement ps;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, role);
			rs= ps.executeQuery();
			rs.next();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		return rs.getInt("role-id");
	}
	
	
	// Returns parent of role
	public static String getParentWithRole(String role) throws SQLException {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "select parent from roles where role= (?)";
		PreparedStatement ps;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, role);
			rs= ps.executeQuery();
			rs.next();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		return rs.getString("parent");
	}
	
	
	// Returns ResultSet of children's of role
	public static ResultSet getChildrensWithRole(String role) throws SQLException {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "select * from roles where parent= (?)";
		PreparedStatement ps;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, role);
			rs= ps.executeQuery();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		return rs;
	}
	
	
	// Update parent of role
	public static void updateParent(String role, String newParent) throws SQLException {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "update roles set parent= (?) where role= (?)";
		PreparedStatement ps;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, newParent);
			ps.setString(2, role);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
	}
	
	public static ArrayList<String> getUsersWithRole(String role) throws SQLException {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		ArrayList<String> result = new ArrayList<String>();
		
		String sql = "select username from users "
				+ "join roles "
				+ "on users.`role-id`=roles.`role-id` "
				+ "where role= (?)";
		PreparedStatement ps;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, role);
			rs= ps.executeQuery();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		
		while(rs.next()) {
			result.add(rs.getString("username"));
		}
		return result;
	}
	
	
	public static String getRoleWithName(String name) throws SQLException {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "select role from roles "
				+ "join users "
				+ "on users.`role-id`=roles.`role-id` "
				+ "where username= (?)";
		PreparedStatement ps;
		ResultSet rs= null;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, name);
			rs= ps.executeQuery();
			rs.next();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		
		return rs.getString("role");
	}
}
