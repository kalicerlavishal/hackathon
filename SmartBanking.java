package Conceptorientation;
import java.util.*;

class User {
    String userId, name, password;
    List<Account> accounts = new ArrayList<>();

    User(String userId, String name, String password) {
        this.userId = userId;
        this.name = name;
        this.password = password;
    }

    boolean login(String userId, String password) {
        return this.userId.equals(userId) && this.password.equals(password);
    }

    void addAccount(Account account) {
        accounts.add(account);
    }
}

class Account {
    String accountNumber;
    double balance;

    Account(String accNumber) {
        this.accountNumber = accNumber;
        this.balance = 0;
    }

    void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    double getBalance() {
        return balance;
    }
}

class Bank {
    Map<String, User> users = new HashMap<>();

    void addUser(User user) {
        users.put(user.userId, user);
    }

    User loginUser(String userId, String password) {
        User u = users.get(userId);
        if (u != null && u.login(userId, password)) return u;
        return null;
    }
}

public class SmartBanking {
    static Scanner sc = new Scanner(System.in);
    static Bank bank = new Bank();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Smart Banking System ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    registerUser();
                    break;
                case 2:
                    loginUser();
                    break;
                case 3:
                    System.out.println("Thank you for using Smart Banking System!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    static void registerUser() {
        System.out.print("Enter user ID: ");
        String userId = sc.nextLine();
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (bank.users.containsKey(userId)) {
            System.out.println("User ID already exists. Try logging in.");
        } else {
            User user = new User(userId, name, password);
            // Create a default account for the user
            String accNum = "ACC" + (bank.users.size() + 1);
            Account account = new Account(accNum);
            user.addAccount(account);
            bank.addUser(user);
            System.out.println("Registration successful. Your account number is " + accNum);
        }
    }

    static void loginUser() {
        System.out.print("Enter user ID: ");
        String userId = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        User user = bank.loginUser(userId, password);
        if (user != null) {
            System.out.println("Login successful! Welcome, " + user.name);
            userMenu(user);
        } else {
            System.out.println("Invalid credentials! Try again.");
        }
    }

    static void userMenu(User user) {
        Account account = user.accounts.get(0); // assume single account for simplicity
        while (true) {
            System.out.println("\nUser Menu");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Logout");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmt = sc.nextDouble();
                    sc.nextLine();
                    account.deposit(depositAmt);
                    System.out.println("Amount deposited successfully.");
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmt = sc.nextDouble();
                    sc.nextLine();
                    if (account.withdraw(withdrawAmt)) {
                        System.out.println("Withdrawal successful.");
                    } else {
                        System.out.println("Insufficient balance.");
                    }
                    break;
                case 3:
                    System.out.println("Current balance: " + account.getBalance());
                    break;
                case 4:
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
