import CalculatorApp.*;
import org.omg.CosNaming.*;
import org.omg.CosNaming.NamingContextPackage.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import org.omg.PortableServer.POA;

public class CalculatorServer
{
    public static void main(String args[])
    {
        try
        {
            ORB orb = ORB.init(args, null); //Initialize the ORB, start corba runtime.

            POA rootpoa = POAHelper.narrow(                         //POA Portable Object Adapter, It connects servant object with ORB.
                    orb.resolve_initial_references("RootPOA"));

            rootpoa.the_POAManager().activate();        //Activates server object.

            CalculatorImpl calcImpl = new CalculatorImpl();    //Creates implementation object.
            calcImpl.setORB(orb);                              //Sets ORB reference in implementation object.

            org.omg.CORBA.Object ref =                        //Converts Java object into CORBA object.
                    rootpoa.servant_to_reference(calcImpl);

            Calculator href = CalculatorHelper.narrow(ref);    //Narrowing is the process of casting a CORBA object reference to a more specific type. Converts generic object into Calculator type.

            org.omg.CORBA.Object objRef =
                    orb.resolve_initial_references("NameService");  //Gets naming service.

            NamingContextExt ncRef =
                    NamingContextExtHelper.narrow(objRef);

            NameComponent path[] =
                    ncRef.to_name("Calculator");  //Register Object Name in Naming Service., Client will use this name to find server.

            ncRef.rebind(path, href);

            System.out.println("Calculator Server Started...");

            orb.run();  //Start Server
        }

        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
/*
- what server does:
Starts ORB
Creates calculator object
Registers object in Naming Service
Waits for client requests
*/