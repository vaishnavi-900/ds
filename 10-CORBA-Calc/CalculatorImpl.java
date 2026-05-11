import CalculatorApp.*;
import org.omg.CORBA.*;

public class CalculatorImpl extends CalculatorPOA
{
    ORB orb; //Stores ORB reference.

    public void setORB(ORB orb_val) //set ORB 
    {
        orb = orb_val; //Used to initialize ORB.
    }

    public float add(float a, float b) //Performs addition.
    {
        return a + b;
    }

    public float subtract(float a, float b)
    {
        return a - b;
    }

    public float multiply(float a, float b)
    {
        return a * b;
    }

    public float divide(float a, float b)
    {
        if(b == 0)
        {
            System.out.println("Division by zero not possible");
            return 0;
        }

        return a / b;
    }
}
/*
Here calculator operations are implemented.
- CalculatorPOA
is generated automatically from IDL.
This means:
Our class is implementing remote methods.
- 
*/