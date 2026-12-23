/*import java.util.*;
import java.io.*;
class zero
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        String n = sc.next();
        String result=n.replace("0","");
        System.out.println("Result :"+result);
    }
}*/


import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num = sc.nextInt();    
        int ans = 0;
        int multiplier = 1;
        while (num > 0) {
            int lastDigit = num % 10;
            if (lastDigit != 0) {
                ans = ans + (lastDigit * multiplier);
                multiplier = multiplier * 10;
            }
            num = num / 10;
        }

        System.out.println(ans);
    }
}