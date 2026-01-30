package Assignment1;

import java.util.*;

class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    public BankAccount(String accountNumber, String accountHolderName) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = 0.0;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount");
        }
    }

    protected void updateBalance(double newBalance) {
        this.balance = newBalance;
    }

    public String getAccountDetails() {
        return "Account :" + accountNumber + "\nHolder: " + accountHolderName +
                "\nBalance: $" + String.format("%.2f", balance);
    }
}

class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accNo, String holderName, double interestRate) {
        super(accNo, holderName);
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        double interest = getBalance() * interestRate;
        deposit(interest);
        System.out.println("Interest applied: $" + interest);
    }

    public String getAccountDetails() {
        return "Savings Account :" + getAccountNumber() +
                "\nBalance: $" + String.format("%.2f", getBalance()) +
                "\nRate: " + (interestRate * 100) + "%";
    }
}

class CheckingAccount extends BankAccount {
    private double overdraftLimit;

    public CheckingAccount(String accNo, String holderName, double overdraftLimit) {
        super(accNo, holderName);
        this.overdraftLimit = overdraftLimit;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
            return;
        }

        if (getBalance() - amount >= -overdraftLimit) {
            updateBalance(getBalance() - amount);

            if (getBalance() < 0) {
                System.out.println("Overdraft used New balance: $" + getBalance());
            } else {
                System.out.println("Withdrawn: $" + amount);
            }
        } else {
            System.out.println("Withdrawal exceeds overdraft limit!");
        }
    }

    public String getAccountDetails() {
        return "Checking Account :" + getAccountNumber() +
                "\nBalance: $" + String.format("%.2f", getBalance()) +
                "\nLimit: $" + overdraftLimit;
    }
}

public class AssignmentOne {
    public static void main(String[] args) {
        ArrayList<BankAccount> accounts = new ArrayList<>();

        BankAccount savings = new SavingsAccount("SA123", "Abhay", 0.02);
        BankAccount checking = new CheckingAccount("CA456", "Rahul", 500);

        accounts.add(savings);
        accounts.add(checking);

        System.out.println("---Initial Account Details---");
        for (BankAccount acc : accounts) {
            System.out.println(acc.getAccountDetails());
        }

        System.out.println("\n---Transactions ---");
        savings.deposit(200);
        checking.withdraw(100);

        if (savings instanceof SavingsAccount) {
            ((SavingsAccount) savings).applyInterest();
        }

        System.out.println("\n--- Updated Account Details ---");
        for (BankAccount acc : accounts) {
            System.out.println(acc.getAccountDetails());
        }
    }
}

