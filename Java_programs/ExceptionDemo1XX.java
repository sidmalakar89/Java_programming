import java.util.*;

public class ExceptionDemo1XX
{
    public static void main (String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int no1=0, no2=0, Ans=0;

        try
        {
            System.out.println("Enter first nummber:");
            no1=sobj.nextInt();

            System.out.println("Enter Second nummber:");
            no2=sobj.nextInt();

            Ans = no1/no2;  // Exception prone code 
        }
        catch(ArithmeticException aobj)
        {
            System.out.println("Exception occured:"+aobj);
        }
        catch(Exception eobj)
        {
            System.out.println("Inside generic catch:");
        }
        finally
        {
            System.out.println("Inside Finally block");
        }
        System.out.println("Division is:"+Ans);
    }
}