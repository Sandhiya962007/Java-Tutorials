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
       if(a<=90 && b<=90 && c<=90)
       {
          System.out.println("Acute Triangle");
       }
       else if(a==90 || b==90 || c==90)
       {
          System.out.println("Right Triangle");
       }
       else
       {
          System.out.println("Obtuse Triangle");
       }
    }
}
