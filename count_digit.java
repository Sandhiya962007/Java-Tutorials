import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.print("Enter Start number: ");
        int start = sc.nextInt();
        System.out.print("Enter end number: ");
        int end = sc.nextInt();
        for(int i=start;i<=end;i++) {
            System.out.print("Enter a digit to find: ");
            int digit = sc.nextInt();

            int temp = num;
            boolean found = false;

            while (temp > 0) {
                int rem = temp % 10;

                if (rem == digit) {
                    found = true;
                    break;
                }

                temp = temp / 10;
            }

            if (found) {
                System.out.println("Digit found!");
                break;
            } else {
                System.out.println("Digit not found. Try again!");
            }
        }

        sc.close();
    }
}