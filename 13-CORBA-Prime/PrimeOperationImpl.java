import PrimeApp.*;
import org.omg.CORBA.*;

public class PrimeOperationImpl extends PrimeOperationPOA
{
    ORB orb;

    public void setORB(ORB orb_val)
    {
        orb = orb_val;
    }

    public String checkPrime(int num)
    {
        int flag = 0;

        if(num <= 1)
        {
            return num + " is Not Prime";
        }

        for(int i = 2; i <= num / 2; i++)
        {
            if(num % i == 0)
            {
                flag = 1;
                break;
            }
        }

        if(flag == 0)
        {
            return num + " is Prime";
        }
        else
        {
            return num + " is Not Prime";
        }
    }
}