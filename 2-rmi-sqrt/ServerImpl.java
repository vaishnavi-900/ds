import java.rmi.*;
import java.rmi.server.*;
import java.util.*;

public class ServerImpl extends UnicastRemoteObject
	implements ServerIntf {
	
		public ServerImpl() throws RemoteException{
		
		}
		public double sqrt(int num1) throws RemoteException{
			double result =  Math.sqrt(num1);

			return result;
		}
}
		

