import java.io.*;
import java.util.*;
class Denomination
{
  public static void main(String []args){
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter the amount :");
    int amount=sc.nextInt();
    System.out.println("500 x "+amount/500);
    amount=amount%500;
    System.out.println("200 x "+amount/200);
    amount=amount%200;
    System.out.println("100 x "+amount/100);
    amount=amount%100;
    System.out.println("20 x "+amount/20);
    amount=amount%20;
    System.out.println("10 x "+amount/10);
    amount=amount%10;
    System.out.println("5 x "+amount/5);
    amount=amount%5;
    System.out.println("2 x "+amount/2);
    amount=amount%2;
    System.out.println("1 x "+amount/1);
    amount=amount%1;
  }
}