package AccountDetail;

import java.util.HashMap;
import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        HashMap<Integer, Account> accounts = new HashMap<>();
        accounts.put(1234, new Account(5000.0));
        accounts.put(5678, new Account(10000.0));

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account ID: ");
        int id = sc.nextInt();

        if (accounts.containsKey(id)) {
            Account currentAcc = accounts.get(id);
            System.out.println("Login Successful!");

            boolean exit = false;
            while (!exit) {
                System.out.println("\n1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Transaction History");
                System.out.println("5. Exit");
                System.out.print("Choose an option: ");
                
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("Current Balance: ₹" + currentAcc.getBalance());
                        break;
                    case 2:
                        System.out.print("Enter amount to deposit: ");
                        double dAmt = sc.nextDouble();
                        currentAcc.deposit(dAmt);
                        System.out.println("Deposit Successful.");
                        break;
                    case 3:
                        System.out.print("Enter amount to withdraw: ");
                        double wAmt = sc.nextDouble();
                        if (currentAcc.withdraw(wAmt)) {
                            System.out.println("Withdrawal Successful. Please collect your cash.");
                        } else {
                            System.out.println("Insufficient balance!");
                        }
                        break;
                    case 4:
                        currentAcc.showHistory();
                        break;
                    case 5:
                        exit = true;
                        System.out.println("Thank you for using the ATM Simulator.");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }
        } else {
            System.out.println("Account not found.");
        }
        sc.close();
    }
}