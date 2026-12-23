
import java.util.*;

class DigitRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        int n = sc.nextInt();

        int fd = n;
        int power = 1;
        
        while (fd >= 10) {
            fd = fd / 10;
            power = power * 10;
        }

        int temp = n;

        do {
            System.out.println(temp);

            int first = temp / power;
            int remaining = temp % power;

            temp = remaining * 10 + first;

        } while (temp != n);
        
        System.out.println(temp);
    }
}
