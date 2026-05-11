import NumberApp.*;
import org.omg.CORBA.*;

public class NumberOperationImpl extends NumberOperationPOA
{
    ORB orb;

    public void setORB(ORB orb_val)
    {
        orb = orb_val;
    }

    public String checkOddEven(int num)
    {
        if(num % 2 == 0)
        {
            return num + " is Even";
        }
        else
        {
            return num + " is Odd";
        }
    }
}