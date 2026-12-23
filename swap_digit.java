import java.io.*;
import java.util.*;
class Swap_digit
{
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
            System.out.println("Enter the number:");
            int n=sc.nextInt();
            int ld=n%10;
            int fd=n;
            int power=1;
            while(fd>=10 || fd<=-10)
            {         
               fd=fd/10;
               power=power*10;
            }
            int md=(n%power)/10;          
            System.out.println((ld*power)+(md*10)+fd);
     }
}
                