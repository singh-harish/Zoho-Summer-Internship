package Master;

import java.util.ArrayList;

public class NodeBean {
	private String role;
	private ArrayList<String> users;
	private String parent;
	private ArrayList<Node> children;
	
	// Constructors 
	public NodeBean(String role) {
		this.setRole(role);
		setParent(null);
		setChildren(new ArrayList<>());
		setUsers(new ArrayList<>());
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public ArrayList<String> getUsers() {
		return users;
	}

	public void setUsers(ArrayList<String> users) {
		this.users = users;
	}

	public String getParent() {
		return parent;
	}

	public void setParent(String parent) {
		this.parent = parent;
	}

	public ArrayList<Node> getChildren() {
		return children;
	}

	public void setChildren(ArrayList<Node> children) {
		this.children = children;
	}
}	
