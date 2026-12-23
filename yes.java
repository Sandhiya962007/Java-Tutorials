import java.io.*;
import java.util.*;
class Yes_no
{ 
   public static void  main(String []args)
   {
      Scanner sc=new Scanner(System.in);
      int n;
      System.out.println("Enter the n value:");
      n=sc.nextInt();
      System.out.println(n%3==0 || n%7==0?"Yes":"No");
   }
}