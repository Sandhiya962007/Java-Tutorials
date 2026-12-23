import java.util.Scanner;

class InvertAlphabet {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        char result = (ch >= 'a' && ch <= 'z') ? (char)(ch - 32) :
                      (ch >= 'A' && ch <= 'Z') ? (char)(ch + 32) : ch;

        System.out.println("Inverted character = " + result);

        sc.close();
    }
}