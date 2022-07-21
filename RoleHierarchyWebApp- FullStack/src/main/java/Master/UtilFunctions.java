package Master;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class UtilFunctions {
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
	
	
	// Returns parent of role specified 
	public static String getParentWithRole(String role) throws Exception{
		
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "select parent from data where role= (?)";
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
	
	
	// Returns children's of role specified 
	public static ArrayList<String> getChildrenWithRole(String role) throws Exception{
		
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "select children from data where role= (?)";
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
		
		ArrayList<String> childrens= new Gson().fromJson(rs.getString("children"), new TypeToken<ArrayList<String>>() {
        }.getType());
		
		return childrens;
	}
	
	
	// Returns userNames of role specified 
	public static ArrayList<String> getUserNamesWithRole(String role) throws Exception{
		
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "select users from data where role= (?)";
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
		
		ArrayList<String> users= new Gson().fromJson(rs.getString("users"), new TypeToken<ArrayList<String>>() {
        }.getType());
		
		return users;
	}
	
	
	// Updates parent of role specified 
	public static void updateParentWithRole(String role, String parent) {
		
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "update data set parent= (?) where role= (?)";
		PreparedStatement ps;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, parent);
			ps.setString(2, role);
			
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
	}
	
	
	// Updates children's of role specified 
	public static void updateChildrenWithRole(ArrayList<String> children, String reportingToRole) throws Exception{
		
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "update data set children= (?) where role= (?)";
		PreparedStatement ps;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, new Gson().toJson(children));
			ps.setString(2, reportingToRole);
			
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
	}
	
	
	// Updates users of role specified 
	public static void updateUserNamesWithRole(ArrayList<String> users, String role) throws Exception{
		
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "update data set users= (?) where role= (?)";
		PreparedStatement ps;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, new Gson().toJson(users));
			ps.setString(2, role);
			
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
	}
}
