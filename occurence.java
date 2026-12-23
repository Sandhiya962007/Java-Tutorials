import java.io.*;
import java.util.*;
class occurence
{
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
            System.out.println("Enter the number:");
            int n=sc.nextInt();
            System.out.println("Enter the digit:");
            int d=sc.nextInt();
            int count=0;
            while(n>0)
            {
                int digit=n%10;
                if(digit==d)
                {
                    count++;
                }
                n=n/10;
            }
            System.out.println("count:"+count);
     }
}
                