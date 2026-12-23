import java.io.*;
import java.util.*;
class Digit 
{
    public static void main (String []args)
    {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter the n value:");
       int n=sc.nextInt();
       while(n>0)
       {
          
          if(n%10==5)
          { 
             System.out.println("pass");
             return;
          }
          n=n/10;
       }
       System.out.println("fail");
    }
}
