import java.io.*;
import java.util.*;
class Add_sub
{ 
   public static void  main(String []args)
   {
      Scanner sc=new Scanner(System.in);
      int a,b;
      System.out.println("Enter the a value:");
      a=sc.nextInt();
      System.out.println("Enter the a value:");
      b=sc.nextInt();
      int sum=a-(-b);
      int diff=a+(b*(-1));
      System.out.println("sum:"+sum);
      System.out.println("diff:"+diff);
    }
}