import java.io.*;
import java.util.*;
class Triangle 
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
       if(a==b && b==c)
       {
          System.out.println("Equilateral triangle");
       }
       else if(a==b || b==c)
       {
          System.out.println("Isoceles Triangle");
       }
       else
       {
          System.out.println("Scalene Triangle");
       }
    }
}