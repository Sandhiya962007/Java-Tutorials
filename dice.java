import java.io.*;
import java.util.*;
class Dice{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice, dice, sum = 0;
        int investment=sc.nextInt();
        System.out.println("Total Investment:"+investment);
        choice = (int)(Math.random()*18)+1;
        choice=15;
        System.out.println("Choice is :" + choice);
        int bet=sc.nextInt();
        System.out.println("Bet:"+bet);
        for (int i = 1; i <= 3; i++) {
             char ch;
             System.out.println("want to play press y");
             ch=sc.next().charAt(0);
             if(ch=='Y' ||ch=='y'){
             dice = (int)(Math.random() * 6) + 1;
             System.out.println("Turn-" + i + ": " + dice);
             sum = sum + dice;}
            }
            System.out.println("Total sum = " + sum);
            if (sum == choice) {
                System.out.println("Won");
            }
            else {
                System.out.println("Lose");
            }   
      }
}
   

  
