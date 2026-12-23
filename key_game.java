import java.io.*;
import java.util.*;
class Key
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        int point=0,a=0,b=0 ;
        int key;
        key=(int)(Math.random()*25)+1;
        //System.out.println("Random key is :"+key);

        System.out.println("=== Find the key value from this range ===");
        for(int i=0;i<5;i++)
        {
            for(int j=1;j<=5;j++)
            {
                int num = i*5+j;
                System.out.print(num+" ");
            }
            System.out.println();
        }
        for(int k=1;k<=2;k++){
        for(int i=1;i<=3;i++)
        {
            System.out.println("Enter your guess by player A:");
            int guess=sc.nextInt();
            if(guess==key)
            {
                 System.out.println("You found the key");
                 a=400-(i*100);
                 break;
            }
            else
            {
                  System.out.println("Try again!");
            }
         }
         System.out.println("Player A's point :"+a);
         System.out.println("Player B are you ready press (Y/N): ");
         char ch=sc.next().charAt(0);
         System.out.println((ch=='Y'||ch=='y')?" Yes I am ready ":" No i am not ready");
         for(int i=1;i<=3;i++)
        {
            System.out.println("Enter your guess by player B :");
            int guess=sc.nextInt();
            if(guess==key)
            {
                 System.out.println("You found the key");
                 b=400-(i*100);
                 break;
            }
            else
            {
                  System.out.println("Try again!");
            }
         }
         System.out.println("Player b's point :"+b);
         
         System.out.println("Both players are ready to the next round !");
         System.out.println("Key has been changed !");
         int key_1=(int)(Math.random()*25+1);
         break;
         //System.out.println("changed key "+key_1);
         }
         

         if(a>b)
         {
            System.out.println("Player A is winner !"); 
         }
         else if(b>a){
            System.out.println("Player B is winner !"); 
         }
         else{
            System.out.println("Tie!"); 
         }
     }
}
        

