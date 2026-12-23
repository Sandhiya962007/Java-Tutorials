import java.util.*;

class Automorphic_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = sc.nextInt();
        int sq = n * n;         
        int temp = n;            
        boolean isAutomorphic = true;
        while (temp > 0) {
            if (temp % 10 != sq % 10) {
                isAutomorphic = false;
                break;
            }
            temp = temp / 10;    
            sq = sq / 10;        
        }

        if (isAutomorphic) {
            System.out.println("The given number is an automorphic number");
        } else {
            System.out.println("The given number is not an automorphic number");
        }
    }
}