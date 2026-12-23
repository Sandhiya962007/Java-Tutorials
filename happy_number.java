import java.util.*;
import java.io.*;
class Happy_number
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = sc.nextInt();
        int temp=n;
        while(temp!=1 && temp!=4)
        {
           int sum=0;
           while(temp>0)
           { 
              int digit = temp%10;
              int squ=digit*digit;
              sum=sum+squ;
              temp=temp/10;
            
           }
           temp=sum;
        }
        if(temp==1)
        {
            System.out.println("The given number is a Happy number! ");
        }
        else
        {
            System.out.println("The given number is not a Happy number! ");
        }
    }
}
 