import java.io.*;
import java.util.*;
class Digit 
{
    public static void main (String []args)
    {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter the a value:");
       int a=sc.nextInt();
       System.out.println("Enter the b value:");
       int b=sc.nextInt();
       for(int i=a; i<=b ;i++)
       {
          int n=i;
          while(n>0)
          {
             if(n%10==5)
             {
                break;
             }
             n=n/10;
          }
          if(n>0 && n%10 ==5)
          {
             System.out.println("pass");
          }
          else
          {
             System.out.println(i);
          }
       }
    }
}
