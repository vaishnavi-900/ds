import java.rmi.*;
import java.util.Scanner;



public class Client{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		try{
			String serverURL = "rmi://localhost/Server";
			ServerIntf serverIntf = (ServerIntf) Naming.lookup(serverURL);
			
			System.out.print("Enter Number 1: ");
			int num1 = sc.nextInt();

			System.out.print("Enter Number 2: ");
			int num2 = sc.nextInt();
	
		
			System.out.println("--------------- Results ---------------");
			System.out.println("Multiplication of the Number Is: " + serverIntf.mul(num1,num2));
			
			
		}catch(Exception e){
			System.out.println("Exception Occurred At Client!" + e.getMessage());
		}
		
	}

}
