/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CLICK
 */
abstract class BankAccount {
    double balance;

    abstract void deposit(double amount);
    abstract void withdraw(double amount);
}

class SavingsAccount extends BankAccount {
    void deposit(double amount) {
        balance += amount;
        System.out.println("Savings Account: Deposited " + amount + ", New Balance: " + balance);
    }

    void withdraw(double amount) {
        if(amount <= balance) {
            balance -= amount;
            System.out.println("Savings Account: Withdrawn " + amount + ", New Balance: " + balance);
        } else {
            System.out.println("Savings Account: Insufficient balance");
        }
    }
}

class CurrentAccount extends BankAccount {
    void deposit(double amount) {
        balance += amount;
        System.out.println("Current Account: Deposited " + amount + ", New Balance: " + balance);
    }

    void withdraw(double amount) {
        balance -= amount; // Current account can go negative
        System.out.println("Current Account: Withdrawn " + amount + ", New Balance: " + balance);
    }
}

public class TestBank {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount();
        CurrentAccount ca = new CurrentAccount();

        sa.deposit(1000);
        sa.withdraw(500);
        sa.withdraw(600);

        ca.deposit(2000);
        ca.withdraw(2500);
    }
}
