package Master;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Queue;

public class dbCommands {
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
	
	
	// Add root role  Q1
	public static void insertRootRole(String role) {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "insert into roles (role, parent) values (?,?)";
		PreparedStatement ps;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, role);
			ps.setString(2, null);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
	}
	
	
	// Add subRole to parentRole  Q2
	public static void insertSubRole(String subRole, String reportingToRole) {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "insert into roles (role, parent) values (?,?)";
		PreparedStatement ps;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, subRole);
			ps.setString(2, reportingToRole);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
	}
	
	
	// Display roles  Q3
	public static ArrayList<String> retLevelOrderTraversal() throws SQLException{
		ArrayList<String> result = new ArrayList<>();
		Queue<String> queue= new LinkedList<String>();
		
		String rootRole=  utility.getRootRole();
		queue.offer(rootRole);
		
		while(!queue.isEmpty()) {
			String top= queue.poll();
			result.add(top);
			
			ResultSet rs= utility.getChildrensWithRole(top);
			while(rs.next()) {
				queue.offer(rs.getString("role"));
			}
		}
		return result;
	}
	
	
	// Delete role  Q4
	public static void deleteRole(String delRole, String transferToRole) throws SQLException {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		ResultSet childrens= utility.getChildrensWithRole(delRole);
		while(childrens.next()) {
			utility.updateParent(childrens.getString("role"), transferToRole);
		}
		
		String sql= "delete users from users join roles on roles.`role-id`=users.`role-id` where role= (?)";
		PreparedStatement ps;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, delRole);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		
		sql= "delete from roles where role= (?)";
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, delRole);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
	}
	
	
	// Add userName corresponding to role
	public static void addUsername(String userName, String role) throws SQLException {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "insert into users values ((select `role-id` from roles where role=(?)), (?))";
		PreparedStatement ps;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, role);
			ps.setString(2, userName);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
	}
	
	
	// Returns
	public static LinkedHashMap<String, ArrayList<String>> getUsersAndRole() throws SQLException {
		
		LinkedHashMap<String, ArrayList<String>> map= new LinkedHashMap<String, ArrayList<String>>();
		ArrayList<String> roles= dbCommands.retLevelOrderTraversal();
		
		for(String role: roles) {
			ArrayList<String> users= utility.getUsersWithRole(role);
			map.put(role, users);
		}
		return map;	
	}
	
	
	// Returns users and subUsers
	public static LinkedHashMap<ArrayList<String>, ArrayList<String>> getUsersAndSubusers() throws SQLException {
		
		LinkedHashMap<ArrayList<String>, ArrayList<String>> map= new LinkedHashMap<>();
		ArrayList<String> roles= dbCommands.retLevelOrderTraversal();
		
		for(String role: roles) {
			ArrayList<String> users= utility.getUsersWithRole(role);
			ArrayList<String> subUsers = new ArrayList<>();
			
			ResultSet rs= utility.getChildrensWithRole(role);
			while(rs.next()) {
				String childRole= rs.getString("role");
				ArrayList<String> names= utility.getUsersWithRole(childRole);
				subUsers.addAll(names);
			}
			map.put(users, subUsers);
		}
		return map;	
	}
	
	
	public static void deleteUser(String userName) throws SQLException {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "delete from users where username= (?)";
		PreparedStatement ps;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, userName);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
	}
	
	
	public static int numberOfUsersFromTop(String user) throws SQLException {
		
		int cnt=0;
		String rootRole= utility.getRootRole();
		
		String parent= utility.getRoleWithName(user);
		parent= utility.getParentWithRole(parent);
		if(parent == null) {
			return 0;
		}
		
		while(!parent.equals(rootRole)) {
			cnt+= utility.getUsersWithRole(parent).size();
			parent= utility.getParentWithRole(parent);
		}
		cnt+= utility.getUsersWithRole(rootRole).size(); 
		
		return cnt;
	}
	
	
	// Returns Height of Hierarchy
	public static Integer calcHeight(String role) throws Exception {
		
		ResultSet children= utility.getChildrensWithRole(role);
		
		int height=0;
		while(children.next()) {
			// Recursion finds max height checking all of its children's
			height= Math.max(height, calcHeight(children.getString("role")));
		}
		
		return height+1;
	}
	
	
	// Common Boss for user1 and user2
	public static String commonBoss(String user1, String user2) throws Exception {
		
		String commonBossRole=null;
		HashSet<String> set= new HashSet<>();
		
		String rootRole= utility.getRootRole();
		String role1= utility.getRoleWithName(user1);
		String role2= utility.getRoleWithName(user2);
		
		String parent1= utility.getParentWithRole(role1);
		while(!parent1.equals(rootRole)) {
			set.add(parent1);
			parent1= utility.getParentWithRole(parent1);
		}
		set.add(parent1);
		
		String parent2= utility.getParentWithRole(role2);
		while(!parent2.equals(rootRole)) {
			if(set.contains(parent2)) {
				commonBossRole = parent2;
				break;
			}
			parent2= utility.getParentWithRole(parent2);
		}
		if(commonBossRole==null && set.contains(parent2)) {
			commonBossRole = parent2;
		}
		
		return commonBossRole;
	}
	
}
