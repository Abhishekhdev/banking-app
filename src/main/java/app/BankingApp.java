package app;

import model.User;
import service.BankingService;
import java.util.Scanner;

public class BankingApp {
    static BankingService bankingService = new BankingService();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- Banking App Menu ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1: register(); break;
                case 2: login(); break;
                case 3: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!"); break;
            }
        } while(choice != 3);
    }

    static void register() {
        System.out.print("Enter name: "); String name = sc.nextLine();
        System.out.print("Enter email: "); String email = sc.nextLine();
        System.out.print("Enter password: "); String password = sc.nextLine();
        System.out.print("Enter initial balance: "); double balance = sc.nextDouble();
        sc.nextLine();

        User user = new User(name, email, password, balance);
        bankingService.registerUser(user);
        System.out.println("User registered successfully!");
    }

    static void login() {
        System.out.print("Enter email: "); String email = sc.nextLine();
        System.out.print("Enter password: "); String password = sc.nextLine();

        User user = bankingService.login(email, password);
        if(user != null) {
            System.out.println("Login successful!");
            userMenu(user);
        } else {
            System.out.println("Invalid email or password!");
        }
    }

    static void userMenu(User user) {
        int choice;
        do {
            System.out.println("\n--- User Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer");
            System.out.println("4. View Transactions");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1:
                    System.out.print("Enter amount to deposit: "); double deposit = sc.nextDouble(); sc.nextLine();
                    bankingService.deposit(user, deposit);
                    System.out.println("Deposited successfully!");
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: "); double withdraw = sc.nextDouble(); sc.nextLine();
                    if(bankingService.withdraw(user, withdraw))
                        System.out.println("Withdraw successful!");
                    else
                        System.out.println("Insufficient balance!");
                    break;
                case 3:
                    System.out.print("Enter recipient email: "); String toEmail = sc.nextLine();
                    System.out.print("Enter amount to transfer: "); double transferAmount = sc.nextDouble(); sc.nextLine();
                    User toUser = bankingService.login(toEmail, ""); // just fetch user by email
                    for(User u : bankingService.getUsers()) {
                        if(u.getEmail().equals(toEmail)) toUser = u;
                    }
                    if(toUser != null && bankingService.transfer(user, toUser, transferAmount))
                        System.out.println("Transfer successful!");
                    else
                        System.out.println("Transfer failed!");
                    break;
                case 4:
                    System.out.println("Balance: " + user.getBalance());
                    bankingService.showTransactions(user);
                    break;
                case 5:
                    System.out.println("Logging out...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while(choice != 5);
    }
}
