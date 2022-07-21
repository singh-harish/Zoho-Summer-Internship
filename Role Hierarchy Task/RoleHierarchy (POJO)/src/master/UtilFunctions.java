package master;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

public class UtilFunctions {
	public static Node search(Node root, String data){
	
		if(root==null || data.equals(root.getRole())) {
			return root;
		}
		Queue<Node> queue= new LinkedList<>();
		queue.offer(root);
		
		while(queue.isEmpty() != true) {
			Node element= queue.poll();
			if(data.equals(element.getRole())) {
				return element;
			}
			
			ArrayList<Node> neighbours= element.getChildren();
			for(Node neigh: neighbours) {
				queue.offer(neigh);
			}
		}
		return null;
	}
	
	public static Node searchUser(Node root, String data){
		
		if(root==null) {
			return root;
		}
		Queue<Node> queue= new LinkedList<>();
		queue.offer(root);
		
		while(queue.isEmpty() != true) {
			Node element= queue.poll();
			ArrayList<String> names= element.getUsers();
			for(String name: names) {
				if(name.equals(data)) return element;
			}
			
			ArrayList<Node> neighbours= element.getChildren();
			for(Node neigh: neighbours) {
				queue.offer(neigh);
			}
		}
		return null;
	}
	
	public static void levelOrderTraversal(Node root) {
		if(root==null) {
			return;
		}
		Queue<Node> queue= new LinkedList<>();
		queue.offer(root);
		
		while(queue.isEmpty() != true) {
			Node element= queue.poll();
			System.out.print(element.getRole()+ " ");
			
			ArrayList<Node> neighbours= element.getChildren();
			for(Node neigh: neighbours) {
				queue.offer(neigh);
			}
		}
	}
	
	public static void levelOrderTraversalNamePrint(Node root) {
		if(root==null) {
			return;
		}
		Queue<Node> queue= new LinkedList<>();
		queue.offer(root);
		
		while(queue.isEmpty() != true) {
			Node element= queue.poll();
			element.getUsers().forEach((name) -> System.out.print(name+", "));
			
			ArrayList<Node> neighbours= element.getChildren();
			for(Node neigh: neighbours) {
				queue.offer(neigh);
			}
		}
	}
	
	public static boolean isChild(Node transfer, Node del) {
		Node find= search(del, transfer.getRole());
		
		if(find != null) return true;
		else return false;
	}

	public static void traverseAndPrint(Node root) {
		if(root==null) {
			return;
		}
		Queue<Node> queue= new LinkedList<>();
		queue.offer(root);
		
		while(queue.isEmpty() != true) {
			Node element= queue.poll();
			element.getUsers().forEach((name) -> System.out.print(name+","));
			System.out.print(" : ");
			UtilFunctions.levelOrderTraversalNamePrint(element);
			System.out.println();
			
			ArrayList<Node> neighbours= element.getChildren();
			for(Node neigh: neighbours) {
				queue.offer(neigh);
			}
		}
		
	}
	
	public static Integer calcHeight(Node root) {
		if(root==null) {
			return 0;
		}
		
		ArrayList<Node> childrens= root.getChildren();
		int height= 0;
		for(Node child: childrens) {
			height= Math.max(height, calcHeight(child));
		}
		
		return (height+1);
	}
	
	public static Integer calc(Node root) {
		int count=0;
		if(root==null) return count;
		
		Queue<Node> queue= new LinkedList<>();
		queue.offer(root);
		++count;
		
		while(queue.isEmpty() != true) {
			Node element= queue.poll();
			System.out.print(element.getRole()+ " ");
			
			ArrayList<Node> neighbours= element.getChildren();
			for(Node neigh: neighbours) {
				queue.offer(neigh);
			}
		}
		
		return count;
	}
	
	public static String topMostCommonBoss(Node user1, Node user2) {
		HashSet<String> set= new HashSet<>();
		
		while(user1 != null) {
			set.addAll(user1.getUsers());
			user1= user1.getParent();
		}
		
		while(user2 != null) {
			for(String name: user2.getUsers()) {
				if(set.contains(name)) {
					return name;
				}
			}
			user2= user2.getParent();
		}
		
		return null;
	}
	
}
