package Master;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class dbActions {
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
	

	public static void insertNodeBeanToDB(NodeBean node) {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "insert into data (role,users,children,parent) values (?,?,?,?)";
		PreparedStatement ps;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, node.getRole());
			ps.setString(2, new Gson().toJson(node.getUsers()));
			ps.setString(3, new Gson().toJson(node.getChildren()));
			ps.setString(4, node.getParent());
			
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}
	
	
	public static void insertChildToNode(String subRole, String reportingToRole) throws Exception {
		
		ArrayList<String> children= UtilFunctions.getChildrenWithRole(reportingToRole);
		 
		children.add(subRole);	
		UtilFunctions.updateChildrenWithRole(children, reportingToRole);
		
		NodeBean newNode= new NodeBean(subRole);
		newNode.setParent(reportingToRole);
		dbActions.insertNodeBeanToDB(newNode);
	}

	
	public static void deleteRoleAndTransfer(String delRole,String transferToRole) throws Exception {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "select parent,children from data where role= (?)";
		PreparedStatement ps;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, delRole);
			rs= ps.executeQuery();
			rs.next();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		
		String delRolesParent= rs.getString("parent");
		ArrayList<String> childrenToBeDeleted= new Gson().fromJson(rs.getString("children"), new TypeToken<ArrayList<String>>() {
        }.getType());

		// GETTING CHILDRENS OF "TRANSFER TO NODE"	
		ArrayList<String> addChildrensHere= UtilFunctions.getChildrenWithRole(transferToRole);
		
		for(String child: childrenToBeDeleted) {
			addChildrensHere.add(child);
		}
		
		sql = "delete from data where role= (?)";
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, delRole);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		UtilFunctions.updateChildrenWithRole(addChildrensHere, transferToRole);
		
		ArrayList<String> parentsChildren= UtilFunctions.getChildrenWithRole(delRolesParent);
		parentsChildren.remove(delRole);
		
		UtilFunctions.updateChildrenWithRole(parentsChildren, delRolesParent);
	}
	
	public static void insertUsernameToRole(String userName,String role) throws Exception {
		
		ArrayList<String> users= UtilFunctions.getUserNamesWithRole(role);
		
		users.add(userName);
		UtilFunctions.updateUserNamesWithRole(users, role);
	}
	
	public static void displayUsersAndRole() throws Exception {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "select users, role from data";
		PreparedStatement ps;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement(sql);
			rs= ps.executeQuery();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		
		while(rs.next()) {
			ArrayList<String> users= new Gson().fromJson(rs.getString("users"), new TypeToken<ArrayList<String>>() {
	        }.getType());
			String role= rs.getString("role");
			
			for(String user: users) {
				System.out.println(user+ " : "+ role);
			}
		}
	}
	
	public static void displayUsersAndSubusers() throws Exception {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "select users, children from data";
		PreparedStatement ps;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement(sql);
			rs= ps.executeQuery();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		
		while(rs.next()) {
			ArrayList<String> users= new Gson().fromJson(rs.getString("users"), new TypeToken<ArrayList<String>>() {
	        }.getType());
			ArrayList<String> subUsers= new Gson().fromJson(rs.getString("children"), new TypeToken<ArrayList<String>>() {
	        }.getType());
			
			for(String user: users) {
				System.out.print(user+ ", ");
			}
			System.out.print(" : ");
			
			for(String subUser: subUsers) {
				var subUserNames= UtilFunctions.getUserNamesWithRole(subUser);
				for(String subUserName: subUserNames) {
					System.out.print(subUserName+ ", ");
				}
			}
			System.out.println();
		}
	}
	
	public static void deleteUser(String userNameToDelete) throws Exception {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "select users, role from data";
		PreparedStatement ps;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement(sql);
			rs= ps.executeQuery();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		
		String role = null;
		ArrayList<String> users = null;
		while(rs.next()) {
			role= rs.getString("role");
			users= new Gson().fromJson(rs.getString("users"), new TypeToken<ArrayList<String>>() {
	        }.getType());
	
			if(users.contains(userNameToDelete)) {
				users.remove(userNameToDelete);
			}
		}
		
		UtilFunctions.updateUserNamesWithRole(users, role);
	}
	
	public static Integer numberOfUsersFromTop(String userPriority) throws Exception {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		int count=0;
		
		String sql = "select users, parent from data";
		PreparedStatement ps;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement(sql);
			rs= ps.executeQuery();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		
		String parent = null;
		ArrayList<String> users = null;
		while(rs.next()) {
			users= new Gson().fromJson(rs.getString("users"), new TypeToken<ArrayList<String>>() {
	        }.getType());
	
			if(users.contains(userPriority)) {
				parent= rs.getString("parent");
				break;
			}
		}
		
		while(parent != null) {
			users= UtilFunctions.getUserNamesWithRole(parent);
			parent= UtilFunctions.getParentWithRole(parent);
			
			count+= users.size();
		}
		return count;
	}
	
	public static String topMostCommonBoss(String user1, String user2) throws Exception {
		loadDriver(dbDriver);
		Connection conn = getConnection();
		HashSet<String> set= new HashSet<>();
		
		String sql = "select users, parent from data";
		PreparedStatement ps;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement(sql);
			rs= ps.executeQuery();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		
		String parent = null;
		ArrayList<String> users = null;
		while(rs.next()) {
			users= new Gson().fromJson(rs.getString("users"), new TypeToken<ArrayList<String>>() {
	        }.getType());
	
			if(users.contains(user1)) {
				parent= rs.getString("parent");
				break;
			}
		}
		
		while(parent != null) {
			users= UtilFunctions.getUserNamesWithRole(parent);
			parent= UtilFunctions.getParentWithRole(parent);
			set.addAll(users);
		}
		
		try {
			ps = conn.prepareStatement(sql);
			rs= ps.executeQuery();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		
		parent = null;
		users = null;
		while(rs.next()) {
			users= new Gson().fromJson(rs.getString("users"), new TypeToken<ArrayList<String>>() {
	        }.getType());
	
			if(users.contains(user2)) {
				parent= rs.getString("parent");
				break;
			}
		}
		
		while(parent != null) {
			users= UtilFunctions.getUserNamesWithRole(parent);
			parent= UtilFunctions.getParentWithRole(parent);
			
			for(String user: users) {
				if(set.contains(user)) {
					return user;
				}
			}
		}
		return null;
	}
	
	public static void levelOrderTraversal() throws Exception {
		
		Queue<String> queue= new LinkedList<String>();
		queue.offer("CEO");
		
		while(!queue.isEmpty()) {
			String top= queue.poll();
			System.out.print(top+" ");
			ArrayList<String> users= UtilFunctions.getChildrenWithRole(top);
			
			for(String user: users) {
				queue.offer(user);
			}
		}
		System.out.println();
	}
	
	public static Integer calcHeight(String role) throws Exception {
		
		ArrayList<String> children= UtilFunctions.getChildrenWithRole(role);
		if(children.size()==0) {
			return 1;
		}
		
		int height=0;
		for(String child: children) {
			height= Math.max(height, calcHeight(child));
		}
		return height+1;
	}
	
}
