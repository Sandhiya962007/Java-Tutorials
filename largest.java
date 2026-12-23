/*import java.io.*;
import java.util.*;
class Largest 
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
       System.out.println(( a==b && b==c)?"All the three values are equal":(a>b && a>c)?"A is greater":(b>a && b>c)?"b is greater":(c>a && c>b)?"c is greater":(a==b && a>c)?"A is greater":(b==c && b>a)?"b is greater":(c==a && c>b)?"c is greater":"invalid");

     }
}*/

import java.io.*;
import java.util.*;
class Largest 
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
          System.out.println("All three values are equal");
       }
       else if(a==b || b==c || c==a)
       {
          System.out.println((a==b)?"a and b are equal"+Math.max(a,c)+"is largest":(b==c)?"b and c are equal"+Math.max(b,c)+"is largest":(c==a)?"c and a are equal"+Math.max(c,b)+"is largest":"invalid");
       }
       else
       {
          System.out.println(Math.max(a,Math.max(b,c)));
       }
    }
}      