import java.util.*;
import java.io.*;
class Neon_number
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = sc.nextInt();
        int neon=n+1;
        double neon_value=Math.sqrt(neon);
        System.out.println(neon_value);
        if(neon_value%1==0)
        { 
             System.out.println(" The given number is a neon number !");
        }
        else
        {
             System.out.println(" The give number is not a neon number !");
        }
     }
}