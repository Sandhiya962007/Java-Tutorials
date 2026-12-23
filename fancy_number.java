import java.util.*;
import java.io.*;
class FancyNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = sc.nextInt();
        int temp = n;
        boolean asc = true;
        boolean desc = true;
        while (temp >= 10) {

            int last = temp % 10;
            int prev = (temp / 10) % 10;
            if (prev > last) {
                asc = false;
            }
            if (prev < last) {
                desc = false;
            }
            temp = temp / 10;
        }
        if (asc && !desc) {
            System.out.println("Ascending Fancy Number");
        }
        else if (desc && !asc) {
            System.out.println("Descending Fancy Number");
        }
        else if (asc && desc) {
            System.out.println("All digits are equal");
        }
        else {
            System.out.println("Not a Fancy Number");
        }
    }
}
