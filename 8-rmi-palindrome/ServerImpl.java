import java.rmi.*;
import java.rmi.server.*;

public class ServerImpl extends UnicastRemoteObject
	implements ServerIntf {
	
		public ServerImpl() throws RemoteException{
		
		}
		public boolean pal(String str1) throws RemoteException{
			String reversed = "";

        	for (int i = str1.length() - 1; i >= 0; i--) {
            	reversed += str1.charAt(i);
        	}

        	return str1.equals(reversed);

		}
}
		

