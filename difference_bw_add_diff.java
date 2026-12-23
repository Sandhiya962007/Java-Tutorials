import java.io.*;
import java.util.*;
class add_diff
{
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
            System.out.println("Enter the number:");
            int n=sc.nextInt();  
            int even_sum=0;
            int odd_sum=0;
            while(n>0)
            {
               int digit=n%10;
               
               if(digit%2==0)
               { 
                   even_sum+=digit;
               }
               else
               {
                   odd_sum+=digit;
               }
               n=n/10;
            }
            System.out.println("even sum: "+even_sum);
            System.out.println("odd sum: "+odd_sum);
            int diff=even_sum-odd_sum;
            System.out.println("Final differnece :"+diff);
     }
 }
            