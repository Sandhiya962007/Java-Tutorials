import java.io.*;
import java.util.*;
class Positive_Negative
{
   public static void main(String []args)
   {
     Scanner sc=new Scanner(System.in);
     int a;
     System.out.println("Enter the a value:");
     a=sc.nextInt();
     System.out.println(a==0?"Neither positve nor negative ":a>0?"Positve":"Negative");
    }
}

