import java.rmi.*;
import java.rmi.server.*;

public class ServerImpl extends UnicastRemoteObject
	implements ServerIntf {
	
		public ServerImpl() throws RemoteException{
		
		}
		public double sq(int num1) throws RemoteException{
			double result =  num1*num1;

			return result;
		}
}
		

