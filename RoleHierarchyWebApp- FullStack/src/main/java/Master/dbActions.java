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
	
	
	// Inserts NodeBean directly to DB 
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
	
	
	// Inserting subRole to reportingToRole
	public static void insertChildToNode(String subRole, String reportingToRole) throws Exception {
		
		// Adding subRole to children's of reportingToRole
		ArrayList<String> children= UtilFunctions.getChildrenWithRole(reportingToRole);
		children.add(subRole);	
		UtilFunctions.updateChildrenWithRole(children, reportingToRole);
		
		// Create new NodeBean for child and Insert into DB
		NodeBean newNode= new NodeBean(subRole);
		newNode.setParent(reportingToRole);
		dbActions.insertNodeBeanToDB(newNode);
	}

	
	// Delete delRole and transfer its children's to transferToRole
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

		ArrayList<String> addChildrensHere= UtilFunctions.getChildrenWithRole(transferToRole);
		
		// Adding children's of delRole to transferToRole
		for(String child: childrenToBeDeleted) {
			addChildrensHere.add(child);
			UtilFunctions.updateParentWithRole(child, transferToRole);
		}
		
		UtilFunctions.updateChildrenWithRole(addChildrensHere, transferToRole);
		
		// Deleting the delRole from DB 
		sql = "delete from data where role= (?)";
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, delRole);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}		
		
		// Removing delRole its parent
		ArrayList<String> parentsChildren= UtilFunctions.getChildrenWithRole(delRolesParent);
		parentsChildren.remove(delRole);
		
		UtilFunctions.updateChildrenWithRole(parentsChildren, delRolesParent);
	}
	
	
	// Insert userName to Role
	public static void insertUsernameToRole(String userName,String role) throws Exception {
		
		ArrayList<String> users= UtilFunctions.getUserNamesWithRole(role);
		users.add(userName);
		UtilFunctions.updateUserNamesWithRole(users, role);
	}
	
	
	// Display userNames with his Role (CONSOLE BASED)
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
	
	
	// Returns ResultSet containing userName and their roles
	public static ResultSet retDisplayUsersAndRole() throws Exception {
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
		
		return rs;
	}
	
	
	// Displays userName and subUsers working below him. (CONSOLE BASED)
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
	
	
	// Returns ResultSet containing userName and its subUsers 
	public static ResultSet retDisplayUsersAndSubusers() throws Exception {
		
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
		
		return rs;
	}
	
	
	// Delete userName from DB
	public static void deleteUser(String userNameToDelete) throws Exception {
		
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql = "select * from data";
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
	
			// Removes userName from users 
			if(users.contains(userNameToDelete)) {
				users.remove(userNameToDelete);
				break;
			}
		}
		
		UtilFunctions.updateUserNamesWithRole(users, role);
	}
	
	
	// Returns number of users from top for a particular user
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
		
		// Getting parent of userName of interest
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
		
		// Adding number of users while we reach CEO
		while(parent != null) {
			users= UtilFunctions.getUserNamesWithRole(parent);
			parent= UtilFunctions.getParentWithRole(parent);
			
			count+= users.size();
		}
		return count;
	}
	
	
	// Common Boss for user1 and user2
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
		
		// Adding all users above of user1 into Set<Integer> 
		// while we reach CEO 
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
			
			// Checking if any of users above user2 
			// is inside Set<Integer>
			for(String user: users) {
				if(set.contains(user)) {
					return user;
				}
			}
		}
		return null;
	}
	
	
	// Prints level order traversal (CONSOLE BASED)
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
	
	
	// Returns level order Traversal 
	public static ArrayList<String> retLevelOrderTraversal() throws Exception {
		
		ArrayList<String> result= new ArrayList<>();
		
		Queue<String> queue= new LinkedList<String>();
		queue.offer("CEO");
		
		while(!queue.isEmpty()) {
			String top= queue.poll();
			result.add(top);
			ArrayList<String> children= UtilFunctions.getChildrenWithRole(top);
			
			for(String child: children) {
				queue.offer(child);
			}
		}
		return result;
	}
	
	
	// Returns Height of Hierarchy
	public static Integer calcHeight(String role) throws Exception {
		
		ArrayList<String> children= UtilFunctions.getChildrenWithRole(role);
		if(children.size()==0) {
			return 1;
		}
		
		int height=0;
		for(String child: children) {
			// Recursion finds max height checking all of its children's 
			height= Math.max(height, calcHeight(child));
		}
		return height+1;
	}
	
}
