package model;

import java.util.ArrayList;

public class User {
    private String name;
    private String email;
    private String password;
    private double balance;
    private ArrayList<String> transactions;

    public User(String name, String email, String password, double balance) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.balance = balance;
        this.transactions = new ArrayList<>();
        transactions.add("Account created with balance: " + balance);
    }

    // Getters and Setters
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public ArrayList<String> getTransactions() { return transactions; }

    // Transaction Methods
    public void deposit(double amount) {
        balance += amount;
        transactions.add("Deposited: " + amount + ", Balance: " + balance);
    }

    public boolean withdraw(double amount) {
        if(amount <= balance) {
            balance -= amount;
            transactions.add("Withdrawn: " + amount + ", Balance: " + balance);
            return true;
        }
        return false;
    }

    public void addTransaction(String transaction) {
        transactions.add(transaction);
    }
}
