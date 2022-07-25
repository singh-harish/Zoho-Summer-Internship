package master;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main<T> {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String, String> map= new HashMap<String, String>();
		Scanner scan= new Scanner(System.in);
		
		System.out.print("Enter Root Role Name: ");
		String name= scan.next();
		Node root= new Node(name);
		
		int choice= 100;
		while(choice != 11) {
			System.out.println("\nOperations :");
			System.out.println("1. Add Sub Role.");
			System.out.println("2. Display Roles.");
			System.out.println("3. Delete Role.");
			System.out.println("4. Add User.");
			System.out.println("5. Display Users.");
			System.out.println("6. Display Users and Sub Users.");  
			System.out.println("7. Delete User.");  
			System.out.println("8. Number of users from top."); 
			System.out.println("9. Height of role hierachy.");
			System.out.println("10. Common boss of users.");
			System.out.println("11. Exit");
			System.out.print("\nOperation to be performed : ");
			
			choice= scan.nextInt();
			switch(choice) {
			
			case 1:
				System.out.print("Enter sub role name : ");
				String subRole= scan.next();
				
				System.out.print("Enter reporting to role name : ");
				String reportingToRole= scan.next();
				
				Node findReportingToRoleNode= UtilFunctions.search(root, reportingToRole);
				findReportingToRoleNode.addChild(subRole);
				break;
				
			case 2:
				UtilFunctions.levelOrderTraversal(root);
				break;
				
			case 3:
				System.out.print("Enter the role to be deleted : ");
				String delRole= scan.next();
				
				System.out.print("Enter the role to be transferred : ");
				String transferToRole= scan.next();
				
				Node findDelRole= UtilFunctions.search(root, delRole);
				Node findTransferToRole= UtilFunctions.search(root, transferToRole);
				Node parentOfDelRole= findDelRole.getParent();
				
				if(UtilFunctions.isChild(findTransferToRole, findDelRole)) {	
					for(Node child: findDelRole.getChildren()) {
						parentOfDelRole.addChild(child);
					}
				}
				else {
					for(Node child: findDelRole.getChildren()) {
						findTransferToRole.addChild(child);
					}
				}
				parentOfDelRole.removeChild(findDelRole);
				findDelRole.removeParent();
				break;
				
			case 4:
				System.out.print("Enter User Name : ");
				String userName= scan.next();
				
				System.out.print("Enter Role : ");
				String role= scan.next();
				
				if(map.containsKey(userName)) {
					break;
				}
				map.put(userName, role);
				
				Node findRole= UtilFunctions.search(root, role);
				findRole.setUsers(userName);
				break;
				
			case 5:
				for(HashMap.Entry<String, String> ele: map.entrySet()) {
					System.out.println(ele.getKey()+ " - "+ ele.getValue());
				}
				break;
			
			case 6:
				UtilFunctions.traverseAndPrint(root);
				break;
				
			case 7:
				System.out.print("Enter username to be deleted : ");
				String userNameToDelete= scan.next();
				
				Node findNode= UtilFunctions.searchUser(root, userNameToDelete);
				findNode.removeUser(userNameToDelete);
				map.remove(userNameToDelete);
				break;
				
			case 8:
				System.out.print("Enter username : ");
				String userPriority= scan.next();
				int count=0;
				
				Node findUserNode= UtilFunctions.searchUser(root, userPriority);
				if(findUserNode.getParent()!=null) {
					findUserNode= findUserNode.getParent();
				}
				while(findUserNode != null) {
					count += findUserNode.getUsers().size();
					findUserNode= findUserNode.getParent();
				}			
				System.out.println("Number of users from top : "+ count);
				break;
				
			case 9:
				int height= UtilFunctions.calcHeight(root);
				System.out.println("Height : "+ --height);
				break;
				
			case 10:
				System.out.print("Enter user 1 : ");
				String user1= scan.next();
				
				System.out.print("Enter user 2 : ");
				String user2= scan.next();
				
				Node findUser1= UtilFunctions.searchUser(root, user1);
				Node findUser2= UtilFunctions.searchUser(root, user2);
				String mostCommonBoss= UtilFunctions.topMostCommonBoss(findUser1, findUser2);
				
				System.out.println("Top most common boss : "+ mostCommonBoss);
				break;
				
			case 11:
				break;
				
			default:
				System.out.println("Unrecognised Operation");
			}
		}
		
		System.out.println("***********  EOM  ************");
	}
}
