import java.util.*;



public class TokenRing{

	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Number Of Nodes You Want In The Ring : ");
		int n = sc.nextInt();
		
		System.out.println("Ring Formed Is As Below: ");
		for(int i=0; i<n; i++){
			System.out.print(i + " ");
		}
		
		System.out.println("0"); //Makes circular ring. 0 1 2 3 4 0
		
		
		int choice = 0; //Used for repeating communication.
		
		do{
			System.out.print("Enter Sender : ");  //Node which sends data.
			int sender = sc.nextInt();
			
			System.out.print("Enter Receiver : ");  //Destination node.
			int receiver = sc.nextInt();
			
			System.out.print("Enter Data To Send : ");  //Data/message to send.
			int data = sc.nextInt();
			
			int token = 0;   //Initially token starts from node 0.
			
			System.out.print("Token Passing : ");
			
			for(int i=token; i<sender; i++){     //Token is passed from node 0 to sender node.
				System.out.print(" " + i + "->");
			}
			
			System.out.println(" " + sender);
			System.out.println("Sender:" + sender + " Sending Data: " + data);  //Displays sending information.token = 0 sender = 3. 0->1->2->3. token passed sequentially.
			
			for(int i=sender; i!=receiver; i = (i+1)%n){	//This loop forwards data node by node. (i+1)%n=This creates circular movement.	//Displays sending information. token = 3 sender = 3 receiver = 1. i = (3+1)%5 = 4. i = (4+1)%5 = 0. i = (0+1)%5 = 1. Loop ends when i becomes equal to receiver.
				System.out.println("Data: " + data + " Forwarded By: " + i);  //Each node forwards data.
			}
			
			System.out.println("Receiver: " + receiver + " Received The Data: " + data);  //Final receiver gets message.
			
			token = sender;  //Token now moves ahead.
			
			System.out.print("Do You Want To Send Data Again? If YES Enter 1, If NO Enter 0: ");
			choice = sc.nextInt();
		
		}while(choice == 1);	//do while loop is used to repeat the communication process until the user decides to stop it by entering 0.	
		
	}
}
