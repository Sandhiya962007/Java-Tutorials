import java.io.*;
import java.util.*;
class Digit 
{
    public static void main (String []args)
    {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter the a value:");
       int a=sc.nextInt();
       int last=a%10;
       while(a>=10)
       {
           a=a/10;
       }
       int first = a;
       System.out.println("First :"+first);
       System.out.println("Last :"+last);
     }
}