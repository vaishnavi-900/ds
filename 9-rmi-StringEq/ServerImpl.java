import java.rmi.*;
import java.rmi.server.*;

public class ServerImpl extends UnicastRemoteObject
	implements ServerIntf {
	
		public ServerImpl() throws RemoteException{
		
		}
		public boolean strEq(String str1, String str2) throws RemoteException{

        	return str1.equals(str2);

		}
}
		

