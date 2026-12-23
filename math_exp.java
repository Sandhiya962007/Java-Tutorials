import java.io.*;
import java.util.*;
class Math_Expression 
{
    public static void main (String []args)
    {
       Scanner sc=new Scanner (System.in);
       System.out.println("Enter the a value");
       double a=sc.nextDouble();
       System.out.println("Enter the b value");
       double b=sc.nextDouble();
       System.out.println("The absolute value of a is :"+Math.abs(a));
       System.out.println("The maximum value is :"+Math.max(a,b));
       System.out.println("The minimum value is :"+Math.min(a,b));
       System.out.println("The floor value is :"+Math.floor(a));
       System.out.println("The ceil value is :"+Math.ceil(b));
       System.out.println("The square root value of a is :"+(int)(Math.sqrt(a)));
       System.out.println("The cube root value of a is :"+(int)(Math.cbrt(a)));
       System.out.println("The power value of a is :"+(int)(Math.pow(a,4)));
       System.out.println("The Pi value is :"+Math.PI);
       System.out.println("The random value is :"+Math.random());
       System.out.println("The random value is :"+(int)(Math.random()*100));
       System.out.println("The random value is :"+(int)(Math.random()*1000));
    }
}