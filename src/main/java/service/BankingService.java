package service;

import model.User;
import java.util.ArrayList;

public class BankingService {
    private ArrayList<User> users = new ArrayList<>();

    // Register new user
    public void registerUser(User user) {
        users.add(user);
    }

    // Login user
    public User login(String email, String password) {
        for(User u : users) {
            if(u.getEmail().equals(email) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    // Deposit
    public void deposit(User user, double amount) {
        user.deposit(amount);
    }

    // Withdraw
    public boolean withdraw(User user, double amount) {
        return user.withdraw(amount);
    }

    // Transfer (optional)
    public boolean transfer(User from, User to, double amount) {
        if(from.withdraw(amount)) {
            to.deposit(amount);
            from.addTransaction("Transferred " + amount + " to " + to.getEmail());
            to.addTransaction("Received " + amount + " from " + from.getEmail());
            return true;
        }
        return false;
    }

    // Show transaction history
    public void showTransactions(User user) {
        System.out.println("\n--- Transaction History for " + user.getEmail() + " ---");
        for(String t : user.getTransactions()) {
            System.out.println(t);
        }
    }

    // View all users (for admin panel)
    public void listUsers() {
        System.out.println("\n--- All Users ---");
        for(User u : users) {
            System.out.println(u.getName() + " | " + u.getEmail() + " | Balance: " + u.getBalance());
        }
    }

    public ArrayList<User> getUsers() {
        return users;
    }
}
