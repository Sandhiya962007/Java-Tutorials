import java.io.*;
import java.util.*;
class Simple_Compound
{
   public static void main(String []args)
   {
   Scanner sc= new Scanner(System.in);
   double p;
   System.out.println("Enter the principal amount:");
   p = sc.nextDouble();
   double r;
   System.out.println("Enter the rate:");
   r = sc.nextDouble();
   double n;
   System.out.println("Enter the number of amount:");
   n = sc.nextDouble();
   double SI;
   SI=(p*r*n)/100;
   System.out.println("The simple interest is:"+SI);
   double t;
   System.out.println("Enter the time:");
   t = sc.nextDouble();
   double A;
   A=p*Math.pow(1+(r/n),n*t);
   System.out.println(A);
   double CI;
   CI=A-p;
   System.out.println("The compount interest is:"+CI);
   }
}