package master;

import java.util.ArrayList;

public class Node {
	private String role;
	private ArrayList<String> users;
	private Node parent;
	private ArrayList<Node> children;
	
	// Constructors 
	public Node(String role) {
		this.role= role;
		parent= null;
		children= new ArrayList<>();
		users= new ArrayList<>();
	}
//	public Node(String role, Node parent) {
//		this.role= role;
//		this.parent= parent;
//		children= new ArrayList<>();
//		users= new ArrayList<>();
//	}
	
	// getter and setter for "Role"
	public String getRole() {
		return this.role;
	}
	public void setRole(String role) {
		this.role= role;
	}
	
	// getter for "children"
	public ArrayList<Node> getChildren(){
		return children;
	}
	
	// getter and setter for parent
	public void setParent(Node parent) {
		this.parent= parent;
	}
	public Node getParent() {
		return this.parent;
	}
	
	
	// remove of parent and child
	public void removeParent() {
		this.parent= null;
	}
	public void removeChild(Node del) {
		this.children.remove(del);
	}
	
	// setter for children
	public void addChild(String data) {
		Node child= new Node(data);
		child.setParent(this);
		this.children.add(child);
	}
	public void addChild(Node child) {
		child.setParent(this);
		this.children.add(child);
	}
	
	// check isRoot
	public boolean isRoot() {
		return (this.parent==null);
	}
	
	// check isLeaf
	public boolean isLeaf() {
		return (this.children.size()==0);
	}

	// getter and setter for users
	public ArrayList<String> getUsers() {
		return users;
	}
	public void setUsers(String user) {
		this.users.add(user);
	}
	public void removeUser(String user) {
		this.users.remove(user);
	}
}	
