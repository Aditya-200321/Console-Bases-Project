package com.consoleapps;

import java.util.Scanner;

public class ATM {
	String accHolderName;
 double balance;
	long accNumber;
	 int pin;
	long mobileNumber;
	String bankName;
	String emailId;
	
	
	

	public ATM(String accHolderName, double balance, long accNumber, int pin, long mobileNumber,
			String bankName, String emailId) {
		super();
		this.accHolderName = accHolderName;
		this.balance = balance;
		this.accNumber = accNumber;
		this.pin = pin;
		this.mobileNumber = mobileNumber;
		this.bankName = bankName;
		this.emailId = emailId;
	}



	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);

	    ATM a = new ATM("Aditya", 6000, 1234567890L, 1234, 8520080054L,
	            "Punjab National Bank", "abc@gmail.com");
	    ATM a1 = new ATM("Praneeth", 5000, 937353278320L, 3987, 8437389303983L,
	            "SBI", "def@gmail.com");
	    ATM a2 = new ATM("Durga", 4000, 110102928387L, 9999, 81818181818L,
	            "HDFC", "ghi@gmail.com");
	    ATM a3 = new ATM("Shiva", 3000, 11001100110L, 1144, 412345678L,
	            "ICICI", "jkl@gmail.com");
	    ATM a4 = new ATM("Srikanth", 4500, 220022002200L, 2222,333000333000L,
	            "ABCD", "mno@gmail.com");
	    ATM [] arr = {a,a1,a2,a3,a4};
	    System.out.println("Welcome to Punjab National Bank");
	    System.out.println("Select account");
for(int i =0;i<arr.length;i++) {
	System.out.println((i+1) + "." + arr[i].accHolderName);
}


System.out.print("Enter option: ");
int accChoice = sc.nextInt();

if (accChoice < 1 || accChoice > arr.length) {
    System.out.println("Invalid account selection!");
    return;
}

ATM currentAcc = arr[accChoice - 1]; // Selected account

// PIN validation
int attempts = 3;
while (attempts > 0) {
    System.out.print("Enter PIN: ");
    int enteredPin = sc.nextInt();
    if (enteredPin == currentAcc.pin) {
        break;
    } else {
        attempts--;
        System.out.println("Incorrect PIN! Attempts left: " + attempts);
    }
}

if (attempts == 0) {
    System.out.println("Card blocked! Try after 24 hours.");
    return;
}

// Menu loop
while (true) {
    System.out.println("\n1. Check Balance");
    System.out.println("2. Withdraw");
    System.out.println("3. Deposit");
    System.out.println("4. Change PIN");
    System.out.println("5. Exit");
    System.out.print("Choose option: ");
    int option = sc.nextInt();

    switch (option) {
        case 1:
            System.out.println("Your balance: " + currentAcc.balance);
            break;

        case 2:
            System.out.print("Enter amount to withdraw: ");
            double amount = sc.nextDouble();
            if (amount > 0 && amount <= currentAcc.balance) {
                currentAcc.balance -= amount;
                System.out.println("Withdraw successful! Balance: " + currentAcc.balance);
            } else {
                System.out.println("Insufficient balance!");
            }
            break;

        case 3:
            System.out.print("Enter amount to deposit: ");
            double amt = sc.nextDouble();
            if (amt > 0) {
                currentAcc.balance += amt;
                System.out.println("Deposit successful! Balance: " + currentAcc.balance);
            } else {
                System.out.println("Invalid amount!");
            }
            break;

        case 4:
            System.out.print("Enter old PIN: ");
            int oldPin = sc.nextInt();
            if (oldPin == currentAcc.pin) {
                System.out.print("Enter new PIN: ");
                currentAcc.pin = sc.nextInt();
                System.out.println("PIN updated successfully!");
            } else {
                System.out.println("Incorrect old PIN!");
            }
            break;

        case 5:
            System.out.println("Thank you for using our ATM!");
            return;

        default:
            System.out.println("Invalid option! Try again.");
    }
}
}



	
}