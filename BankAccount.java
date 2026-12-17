public class BankAccount implements BankOperations {

    private String accountHolder;
    private double balance;
    private AccountType accountType;

    // Constructor
    public BankAccount(String accountHolder, double balance, AccountType accountType) {
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.accountType = accountType;
    }

    // Method Overloading - Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful: $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void deposit(double amount, String description) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful: $" + amount);
            System.out.println("Description: " + description);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful: $" + amount);
        } else {
            System.out.println("Insufficient funds or invalid amount.");
        }
    }

    // Display balance
    public void displayBalance() {
        System.out.printf("Current Balance: $%.2f%n", balance);
    }

    // Display account information
    public void displayAccountInfo() {
        System.out.println("\n===== BANK ACCOUNT INFORMATION =====");
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.printf("Balance: $%.2f%n", balance);
        System.out.println("=====================================");
    }
}