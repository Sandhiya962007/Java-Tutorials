
import java.util.*;

class Dice {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice = 15;
        int dice, sum = 0;
        int investment, bet,remaining;
        char ch;

        System.out.println("Enter the Investment:");
        investment = sc.nextInt();

        System.out.println("Total Investment: " + investment);

        System.out.println("Enter the bet amount:");
        bet = sc.nextInt();

        System.out.println("Target is: " + choice);

        for (int i = 1; i <= 3; i++) {
            System.out.println("Round " + i + ":");
            for(int j=1;j<=3;j++){
            dice = (int)(Math.random() * 6) + 1;
            System.out.println("Dice roll "+ j +" : " + dice);
            sum = sum + dice;
            }
            System.out.println("Total sum: " + sum);
            if (sum == choice) {
                System.out.println("You won!");
                remaining = investment + bet;
                System.out.println("Your balance: " + remaining);
            } else {
                System.out.println("You lose!");
                remaining = investment - bet;
                System.out.println("Your balance: " + remaining);
            }
            investment=remaining;
            if (investment <= 0) {
                System.out.println("Insufficient balance!");
                break;
            }
            if (i < 3) {
                System.out.println("if you want to continue? (Y/N)");
                ch = sc.next().charAt(0);
                if (ch != 'Y' && ch != 'y') {
                    System.out.println("Game stopped!");
                    break;
                }
            }
        }
        System.out.println("Final balance: " + investment);
        sc.close();
    }
}
