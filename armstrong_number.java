import java.io.*;
import java.util.*;
class Armstrong 
{
    public static void main(String []args)
    {
         Scanner sc=new Scanner(System.in);
         int sum=0;
         System.out.println("Enter the number:");
         int n=sc.nextInt();
         int temp=n;
         while(n>0)
         {
      	    int digit=n%10;
            sum=sum+(digit*digit*digit);
            n=n/10;
         }
              
         if(sum==temp)
         {  
             System.out.println(temp+" is a Armstrong number ");
         }
         else
         {  
             System.out.println(temp+" is not an Armstrong number ");
         }
    }
}