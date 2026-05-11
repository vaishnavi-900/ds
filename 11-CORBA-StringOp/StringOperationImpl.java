import StringApp.*;
import org.omg.CORBA.*;

public class StringOperationImpl extends StringOperationPOA
{
    ORB orb;

    public void setORB(ORB orb_val)
    {
        orb = orb_val;
    }

    // Reverse single string
    public String reverseString(String str)
    {
        String rev = "";

        for(int i = str.length() - 1; i >= 0; i--)
        {
            rev = rev + str.charAt(i);
        }

        return rev;
    }

    // Reverse both strings
    public String reverseBothStrings(String str1, String str2)
    {
        String rev1 = "";
        String rev2 = "";

        for(int i = str1.length() - 1; i >= 0; i--)
        {
            rev1 = rev1 + str1.charAt(i);
        }

        for(int i = str2.length() - 1; i >= 0; i--)
        {
            rev2 = rev2 + str2.charAt(i);
        }

        return "First Reversed: " + rev1 +
               "\nSecond Reversed: " + rev2;
    }

    // Concatenate strings
    public String concatenateStrings(String str1, String str2)
    {
        return str1 + str2;
    }

    // Check equality
    public boolean checkEqual(String str1, String str2)
    {
        return str1.equals(str2);
    }
}