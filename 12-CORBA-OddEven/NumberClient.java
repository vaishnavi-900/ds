import NumberApp.*;
import org.omg.CosNaming.*;
import org.omg.CORBA.*;

import java.util.Scanner;

public class NumberClient
{
    public static void main(String args[])
    {
        try
        {
            ORB orb = ORB.init(args, null);

            org.omg.CORBA.Object objRef =
                    orb.resolve_initial_references("NameService");

            NamingContextExt ncRef =
                    NamingContextExtHelper.narrow(objRef);

            NumberOperation obj =
                    NumberOperationHelper.narrow(
                            ncRef.resolve_str("NumberService"));

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a number: ");

            int num = sc.nextInt();

            String result = obj.checkOddEven(num);

            System.out.println(result);
        }

        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}