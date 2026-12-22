import java.util.*;

public class ExceptionDemo1
{
    public static void main (String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int no1=0, no2=0, Ans=0;

        System.out.println("Enter first nummber:");
        no1=sobj.nextInt();

        System.out.println("Enter Second nummber:");
        no2=sobj.nextInt();

        Ans = no1/no2;  // Exception prone code 

        System.out.println("Division is:"+Ans);

    }
}
