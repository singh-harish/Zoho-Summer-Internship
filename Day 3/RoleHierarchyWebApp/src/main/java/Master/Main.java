package Master;

import java.util.Scanner;

public class Main<T> {
	
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Scanner scan= new Scanner(System.in);
		NodeBean root = null;
		int choice= 12;
		while(choice != 11) {
			System.out.println("\nOperations :");
			System.out.println("0. Add Root Role.");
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
			
			case 0:
				String name= scan.next();
				root= new NodeBean(name);
				dbActions.insertNodeBeanToDB(root);
				break;
				
			case 1:
				System.out.print("Enter sub role name : ");
				String subRole= scan.next();
				
				System.out.print("Enter reporting to role name : ");
				String reportingToRole= scan.next();
				
				dbActions.insertChildToNode(subRole, reportingToRole);
				break;
				
			case 2:
				dbActions.levelOrderTraversal();
				break;
				
			case 3:
				System.out.print("Enter the role to be deleted : ");
				String delRole= scan.next();
				
				System.out.print("Enter the role to be transferred : ");
				String transferToRole= scan.next();
				
				dbActions.deleteRoleAndTransfer(delRole, transferToRole);
				break;
				
			case 4:
				System.out.print("Enter User Name : ");
				String userName= scan.next();
				
				System.out.print("Enter Role : ");
				String role= scan.next();
				
				dbActions.insertUsernameToRole(userName, role);
				break;
				
			case 5:
				dbActions.displayUsersAndRole();
				break;
			
			case 6:
				dbActions.displayUsersAndSubusers();
				break;
				
			case 7:
				System.out.print("Enter username to be deleted : ");
				String userNameToDelete= scan.next();
				
				dbActions.deleteUser(userNameToDelete);
				break;
				
			case 8:
				System.out.print("Enter username : ");
				String userPriority= scan.next();

				System.out.println("Count : "+ dbActions.numberOfUsersFromTop(userPriority));
				break;
				
			case 9:
				System.out.println("Height : "+ dbActions.calcHeight("CEO"));
				break;
				
			case 10:
				System.out.print("Enter user 1 : ");
				String user1= scan.next();
				
				System.out.print("Enter user 2 : ");
				String user2= scan.next();
				
				System.out.println("Common Boss : "+ dbActions.topMostCommonBoss(user1, user2));
				break;
				
			case 11:
				break;
				
			default:
				System.out.println("Unrecognised Operation");
				break;
			}
		}
		
		System.out.println("***********  EOM  ************");
		
		scan.close();
	}
}
