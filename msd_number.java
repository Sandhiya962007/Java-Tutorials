
import java.util.*;

class MSD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        //n = Math.abs(n);
        int temp = n;
        int count = 0;
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }
        int mid1, mid2, result;
        if (count % 2 != 0) {
            for (int i = 0; i < count / 2; i++) {
                n = n / 10;
            }
            result = n % 10;
        } else {
            for (int i = 0; i < count / 2 - 1; i++) {
                n = n / 10;
            }
            mid1 = n % 10;
            mid2 = (n / 10) % 10;
            result = mid1 + mid2;
        }
        System.out.println("Middle result: " + result);
        if (result == 7) {
            System.out.println("It is a MSD number");
        } else {
            System.out.println("It is not MSD number");
        }
    }
}
