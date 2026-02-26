package src;

import java.util.ArrayList;

public class Account {
    protected String accountHolder;
    protected double balance;
    protected ArrayList<String> history = new ArrayList<>();

    public Account(String name, double initialBalance) {
        this.accountHolder = name;
        this.balance = initialBalance;
        history.add("Account created with balance: " + initialBalance);
    }

    public void deposit(double amount) {
        balance += amount;
        history.add("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            history.add("Failed withdrawal: " + amount + " (Insufficient funds)");
            System.out.println("❌ Insufficient balance!");
        } else {
            balance -= amount;
            history.add("Withdrew: " + amount);
        }
    }

    public void showHistory() {
        System.out.println("\n📜 Transaction History:");
        for (String h : history) {
            System.out.println(h);
        }
    }
}
