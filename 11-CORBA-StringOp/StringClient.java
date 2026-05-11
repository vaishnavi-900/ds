import StringApp.*;
import org.omg.CosNaming.*;
import org.omg.CORBA.*;

import java.util.Scanner;

public class StringClient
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

            StringOperation obj =
                    StringOperationHelper.narrow(
                            ncRef.resolve_str("StringService"));

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter first string: ");
            String str1 = sc.nextLine();

            System.out.print("Enter second string: ");
            String str2 = sc.nextLine();

            System.out.println("\n1. Reverse Both Strings");
            System.out.println("2. Concatenate Strings");
            System.out.println("3. Check Equality");

            System.out.print("Choose operation: ");
            int ch = sc.nextInt();

            switch(ch)
            {
                case 1:
                    System.out.println(
                            obj.reverseBothStrings(str1, str2));
                    break;

                case 2:
                    System.out.println(
                            "Concatenated String: " +
                            obj.concatenateStrings(str1, str2));
                    break;

                case 3:
                    boolean result =
                            obj.checkEqual(str1, str2);

                    if(result)
                        System.out.println("Strings are Equal");
                    else
                        System.out.println("Strings are Not Equal");

                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }

        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}