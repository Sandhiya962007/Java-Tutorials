import java.util.Scanner;

class HotelBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice, quantity;
        double total = 0;
        char again;

        do {
            System.out.println("\n--- HOTEL MENU ---");
            System.out.println("1. Dosa - Rs.30");
            System.out.println("2. Idly - Rs.22.50");
            System.out.println("3. Pongal - Rs.40");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            System.out.print("Enter quantity: ");
            quantity = sc.nextInt();

            if (choice == 1) {
                total =total + 30 * quantity;
            } 
            else if (choice == 2) {
                total =total + 22.50 * quantity;
            } 
            else if (choice == 3) {
                total =total + 40 * quantity;
            } 
            else {
                System.out.println("Invalid choice!");
            }

            System.out.print("Order more? (Y/N): ");
            again = sc.next().charAt(0);

        } while (again == 'Y' || again == 'y');

        System.out.println("Total Bill Amount: Rs." + total);

        sc.close();
    }
}