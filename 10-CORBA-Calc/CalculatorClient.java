import CalculatorApp.*;
import org.omg.CosNaming.*;
import org.omg.CORBA.*;

import java.util.Scanner;

public class CalculatorClient
{
    public static void main(String args[])
    {
        try
        {
            ORB orb = ORB.init(args, null);   //Starts client CORBA environment.

            org.omg.CORBA.Object objRef =
                    orb.resolve_initial_references("NameService");    //Connects to naming service.

            NamingContextExt ncRef =
                    NamingContextExtHelper.narrow(objRef);   //Narrowing is the process of casting a CORBA object reference to a more specific type. Converts generic object into NamingContextExt type.

            Calculator calc =
                    CalculatorHelper.narrow(
                            ncRef.resolve_str("Calculator"));  //Get Calculator Object from Naming Service, Narrow it to Calculator type.

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter first number: ");
            float a = sc.nextFloat();

            System.out.print("Enter second number: ");
            float b = sc.nextFloat();

            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");

            System.out.print("Choose operation: ");
            int ch = sc.nextInt();

            switch(ch)
            {
                case 1:
                    System.out.println("Result = " +
                            calc.add(a, b));
                    break;

                case 2:
                    System.out.println("Result = " +
                            calc.subtract(a, b));
                    break;

                case 3:
                    System.out.println("Result = " +
                            calc.multiply(a, b));
                    break;

                case 4:
                    System.out.println("Result = " +
                            calc.divide(a, b));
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
/*
Takes user input
Calls remote methods
Displays result
*/