import java.io.*;
import java.util.*;
class Perfect_number
{
      public static void main(String []args)
      {
          Scanner sc= new Scanner(System.in);
          System.out.println("Enter the number :");
          int n=sc.nextInt();
          int sum=1;
          for(int i=2;i<=Math.sqrt(n);i++)
          {
             if(n%i==0)
             {
                sum=sum+i;
                if(i!=(n/i))
                {  
                    sum=sum+(n/i);
                }
             }
          }
          if(n>0 && sum==n)
          { 
             System.out.println("The give number is a perfect number!");
          } 
          else
          { 
             System.out.println("The give number is not a perfect number!");
          }
      }
}