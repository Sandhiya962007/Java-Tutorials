import java.util.*;
import java.io.*;
class MissingFancyNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = sc.nextInt();
        int temp = n;
        int asc =1;
        int desc = 1;
        while (temp >= 10) {

            int last = temp % 10;
            int prev = (temp / 10) % 10;
            if (last-prev>1) {
                asc=prev+1;
            }
            if (prev-last>1) {
                desc = last+1;
            }
            temp = temp / 10;
        }
        if (asc !=1) {
            System.out.println("Missing digit :"+asc);
        }
        else if (desc !=1) {
            System.out.println("Missing digit :"+desc);
        }
        else {
            System.out.println("No missing digit found");
        }
    }
}
