import java.util.*;
class atm
{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int balance = 15000;
	int acc = 1987;
	int minimum_balance = 2000;
	int pin=123456;
	int count=0;
	char ch = 'y';
        System.out.println("Welcome to govindaaaaa bank!");
	while(ch=='y'||ch=='Y'){
	System.out.println("1.Pin Generation");
	System.out.println("2.Deposit");
	System.out.println("3.Withdraw");
	System.out.println("4.Balance enquiry");
	System.out.println("Enter your choice: ");
	int choice = sc.nextInt();
	switch(choice){
	    case 1:
	    System.out.println("Enter the pin:");
	    int pins = sc.nextInt();
	    if( pins>99999&& pins<1000000){
	        pin=pins;
	   System.out.println("Pin updated successfully");
	    }
	    else{
	        System.out.println("Enter valid 6 digit");
	    }
	    break;
	    
	   case 2:
        System.out.println("Enter the PIN:");
        int pin1 = sc.nextInt();

        if(pin1 > 99999 && pin1 < 1000000) {
        if(pin1 == pin) {
            System.out.println("Enter Account number:");
            int acc1 = sc.nextInt();

            if(acc1 == acc) {
                System.out.println("Enter the amount to be deposited:");
                int depo = sc.nextInt();

                if(depo > 0) {
                    balance += depo;
                    System.out.println("The deposit of " + depo + " is successful");
                    count++;
                }
                else {
                    System.out.println("Enter valid amount");
                }
            }
            else {
                System.out.println("Invalid Account number");
            }
        }
        else {
            System.out.println("Wrong PIN");
        }
    }
    else {
        System.out.println("Invalid PIN");
    }
    break;
	    
	    case 3:
    System.out.println("Enter the PIN:");
    int pin2 = sc.nextInt();

    if(pin2 > 99999 && pin2 < 1000000) {
        if(pin2 == pin) {
            System.out.println("Enter Account number:");
            int acc2 = sc.nextInt();

            if(acc2 == acc) {
                System.out.println("Enter the amount to withdraw:");
                int with = sc.nextInt();

                if(with > 0 && balance - with >= minimum_balance) {
                    balance -= with;
                    System.out.println("The withdrawal of " + with + " is successful");
                    count++;
                }
                else {
                    System.out.println("Insufficient balance");
                }
            }
            else {
                System.out.println("Invalid account number");
            }
        }
        else {
            System.out.println("Wrong PIN");
        }
    }
    else {
        System.out.println("Invalid PIN");
    }
    break;
	   
	   case 4:
    System.out.println("Enter the PIN:");
    int pin3 = sc.nextInt();

    if(pin3 > 99999 && pin3 < 1000000) {
        if(pin3 == pin) {
            System.out.println("Enter Account number:");
            int acc3 = sc.nextInt();

            if(acc3 == acc) {
                System.out.println("The account balance is " + balance);
                count++;
            }
            else {
                System.out.println("Invalid Account number");
            }
        }
        else {
            System.out.println("Wrong PIN");
        }
    }
    else {
        System.out.println("Invalid PIN");
    }
    break;
	   default:
	   System.out.println("Invalid choice");
	}
	   
	   if(count % 3 == 0 && count != 0){
	       balance-=25;
	       
	   }
	   System.out.println("Return to main page? (Y/N)");
	   ch = sc.next().charAt(0);
	   
	    
	    
	    
	    }
	}
}