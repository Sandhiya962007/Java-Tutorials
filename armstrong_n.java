import java.io.*;
import java.util.*;
class Armstrong_n 
{
    public static void main(String []args)
    {
         Scanner sc=new Scanner(System.in);
         System.out.println("Armstrong number between 100 and 999:");
         for(int n=100 ;n<=999;n++)
         {
            int temp=n;
            int num=n;
            int sum=0;
            while(num>0)
            {
      	        int digit=num%10;
                       sum=sum+(digit*digit*digit);
                       num=num/10;
            }
          if(sum==temp)
         {  
             System.out.println(temp+" is a Armstrong number ");
         }
         
         }
              
         
    }
}