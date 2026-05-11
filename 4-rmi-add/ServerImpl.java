import java.rmi.*;
import java.rmi.server.*;

public class ServerImpl extends UnicastRemoteObject
	implements ServerIntf {
	
		public ServerImpl() throws RemoteException{
		
		}
		public double add(int num1, int num2) throws RemoteException{
			double result =  num1 + num2;

			return result;
		}
}
		

