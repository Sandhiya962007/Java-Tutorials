import java.io.*;
import java.util.*;
class Swap 
{
    public static void main (String []args)
    {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter the a value:");
       int a=sc.nextInt();
       System.out.println("Enter the b value:");
       int b=sc.nextInt();
       System.out.println("Enter the c value:");
       int c=sc.nextInt();
       System.out.println("Enter the d value:");
       int d=sc.nextInt();
       a = a + b + c + d;
       d = a - (b + c + d);
       c = a - (b + c + d);
       b = a - (b + c + d);
       a = a - (b + c + d);
       System.out.println("The a value is :"+a);
       System.out.println("The b value is :"+b);
       System.out.println("The c value is :"+c);
       System.out.println("The d value is :"+d);
    }
}