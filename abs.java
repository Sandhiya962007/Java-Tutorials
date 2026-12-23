import java.io.*;
import java.util.*;
class Absolute
{ 
   public static void  main(String []args)
   {
      Scanner sc=new Scanner(System.in);
      int x;
      System.out.println("Enter the x value:");
      x=sc.nextInt();
      int diff=x-51;
      System.out.println("The difference is :"+diff);
      System.out.println(x>51?(3*diff):Math.abs(diff));
   }
}   