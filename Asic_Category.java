import java.io.*;
import java.util.*;

class Asic_Category {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch;
        
        System.out.println("Enter the character to categorize by ASIC:");
        ch = sc.nextLine().charAt(0); 
        
        String category = (ch >= 'A' && ch <= 'Z') ? "UpperCase" :
                          (ch >= 'a' && ch <= 'z') ? "LowerCase" :
                          (ch >= '0' && ch <= '9') ? "Decimals" :
                          (ch == 32) ? "White space" : "special character";
                          
        System.out.println("The ASIC category is: " + category);
    }
}


//System.out.println(Character.isUpperCase(ch)?"UpperCase":Character.isLowerCase(ch)?"LowerCase":Character.isDecimal(ch)?"Decimal":Character.isWhiteSpace(ch)?"WhiteSpace":"Special Character");//