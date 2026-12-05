package record;


import java.util.Scanner;
import java.text.DecimalFormat;

interface BankOperations {
    void deposit(double amount);
    void withdraw(double amount);
    void displayBalance();
}

class BankAccount implements BankOperations {
    private double balance;
    private final DecimalFormat money = new DecimalFormat("0.00");

    BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
        } else {
            balance += amount;
            System.out.println("Balance = " + money.format(balance));
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful");
            System.out.println("Balance = " + money.format(balance));
        }
    }

    public void displayBalance() {
        System.out.println("Balance = " + money.format(balance));
    }
}

public class main7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Initial Balance: ");
        double initialBalance = sc.nextDouble();

        BankOperations account = new BankAccount(initialBalance);
        int choice;

        do {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    account.deposit(sc.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    account.withdraw(sc.nextDouble());
                    break;

                case 3:
                    account.displayBalance();
                    break;

                case 4:
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 4);

        System.out.println("==========================");
        System.out.println("NAME:VARSHA.S.S");
        System.out.println("REG.NO:2117250020494");
        System.out.println("==========================");

        sc.close();
    }
}

