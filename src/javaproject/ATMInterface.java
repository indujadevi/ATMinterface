package javaproject;

import java.util.Scanner;

class BankAccount {

    String name;
    String userName;
    String password;
    String accountNo;
    float balance = 10000f;
    int transactions = 0;
    String transactionHistory = "";
    Scanner sc = new Scanner(System.in);

    public void register() {
        System.out.println("\nEnter your Name: ");
        this.name = sc.nextLine();
        System.out.println("\nEnter your Username: ");
        this.userName = sc.nextLine();
        System.out.println("\nEnter your Password: ");
        this.password = sc.nextLine();
        System.out.println("\nEnter your Account Number: ");
        this.accountNo = sc.nextLine();
        System.out.println("\nRegistration Successful. Please log in to your Bank Account.");
    }

    public boolean login() {
        boolean isLogin = false;
        while (!isLogin) {
            System.out.println("\nEnter your username: ");
            String enteredUsername = sc.nextLine();
            if (enteredUsername.equals(userName)) {
                while (!isLogin) {
                    System.out.println("\nEnter your password: ");
                    String enteredPassword = sc.nextLine();
                    if (enteredPassword.equals(password)) {
                        System.out.println("\nLogin Successful!");
                        isLogin = true;
                    } else {
                        System.out.println("\nIncorrect Password. Try again.");
                    }
                }
            } else {
                System.out.println("\nUsername not found. Try again.");
            }
        }
        return isLogin;
    }

    public void withdraw() {
        System.out.println("\nEnter Amount to Withdraw: ");
        float amount = sc.nextFloat();
        if (amount > 0 && balance >= amount) {
            transactions++;
            balance -= amount;
            System.out.println("\nWithdrawal Successful.");
            transactionHistory += amount + " Rs withdrawn\n";
        } else if (amount <= 0) {
            System.out.println("\nInvalid amount.");
        } else {
            System.out.println("\nInsufficient Balance.");
        }
    }

    public void deposit() {
        System.out.println("\nEnter Amount to Deposit: ");
        float amount = sc.nextFloat();
        if (amount > 0 && amount <= 10000f) {
            transactions++;
            balance += amount;
            System.out.println("\nDeposit Successful.");
            transactionHistory += amount + " Rs deposited\n";
        } else if (amount <= 0) {
            System.out.println("\nInvalid amount.");
        } else {
            System.out.println("\nSorry. The deposit limit is 10000.");
        }
    }

    public void transfer() {
        sc.nextLine(); // clear buffer
        System.out.println("\nEnter Recipient's Name: ");
        String recipient = sc.nextLine();
        System.out.println("\nEnter Amount to Transfer: ");
        float amount = sc.nextFloat();

        if (amount > 0 && balance >= amount) {
            if (amount <= 50000f) {
                transactions++;
                balance -= amount;
                System.out.println("\nSuccessfully transferred to " + recipient);
                transactionHistory += amount + " Rs transferred to " + recipient + "\n";
            } else {
                System.out.println("\nSorry. The transfer limit is 50000.");
            }
        } else if (amount <= 0) {
            System.out.println("\nInvalid amount.");
        } else {
            System.out.println("\nInsufficient Balance.");
        }
    }

    public void checkBalance() {
        System.out.println("\nCurrent Balance: " + balance + " Rs");
    }

    public void transHistory() {
        if (transactions == 0) {
            System.out.println("\nNo Transactions happened yet.");
        } else {
            System.out.print("\nTransaction History:\n" + transactionHistory);
        }
    }
}

public class ATMInterface {

    public static int takenIntegerInput(int limit) {
        Scanner sc = new Scanner(System.in);
        int input = 0;
        boolean flag = false;

        while (!flag) {
            try {
                input = sc.nextInt();
                if (input >= 1 && input <= limit) {
                    flag = true;
                } else {
                    System.out.println("Choose a number between 1 and " + limit);
                }
            } catch (Exception e) {
                System.out.println("Enter only integer value.");
                sc.nextLine(); // clear invalid input
            }
        }
        return input;
    }

    public static void main(String[] args) {
        System.out.println("\n******************** WELCOME TO GOVARDHAN ATM INTERFACE *******************");
        System.out.println("\n1. Register \n2. Exit");
        System.out.print("Choose one option: ");
        int choose = takenIntegerInput(2);

        if (choose == 1) {
            BankAccount b = new BankAccount();
            b.register();

            while (true) {
                System.out.println("\n1. Login \n2. Exit");
                System.out.print("Enter your choice: ");
                int ch = takenIntegerInput(2);

                if (ch == 1) {
                    if (b.login()) {
                        System.out.println("\n******************** WELCOME BACK " + b.name + " *******************");
                        boolean isFinished = false;
                        while (!isFinished) {
                            System.out.println("\n1. Withdraw \n2. Deposit \n3. Transfer \n4. Check Balance \n5. Transaction History \n6. Exit");
                            System.out.print("Enter your choice: ");
                            int c = takenIntegerInput(6);

                            switch (c) {
                                case 1 -> b.withdraw();
                                case 2 -> b.deposit();
                                case 3 -> b.transfer();
                                case 4 -> b.checkBalance();
                                case 5 -> b.transHistory();
                                case 6 -> isFinished = true;
                            }
                        }
                    }
                } else {
                    System.exit(0);
                }
            }
        } else {
            System.exit(0);
        }
    }
}
