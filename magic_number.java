
import java.util.*;

class Magic_number
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int rev = 0;
        System.out.println("Enter the number:");
        int n = sc.nextInt();
        int original = n;
        int temp = n;
        while(temp > 0)
        {
            int digit = temp % 10;
            sum= sum + digit;
            temp = temp / 10;
        }    
        temp = n;
        int sumt=sum;
        while(sumt > 0)
        {
            int digit = sumt % 10;
            rev = rev * 10 + digit;
            sumt=sumt / 10;
        }
        int magic = sum* rev;
        System.out.println("Sum of digits: " + sum);
        System.out.println("Reverse: " + rev);
        System.out.println("Product: " + magic);
        if(magic == original)
        {
            System.out.println("The given number is a magic number!");
        }
        else
        {
            System.out.println("The given number is not a magic number!");
        }
        sc.close();
    }
}
