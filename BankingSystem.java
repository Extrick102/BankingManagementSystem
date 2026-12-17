public class BankingSystem {

    public static void main(String[] args) {

        // Create a bank account
        BankAccount account = new BankAccount(
                "John Smith",
                1000.00,
                AccountType.SAVINGS
        );

        // Display account information
        account.displayAccountInfo();

        // Make a deposit
        account.deposit(500.00);

        // Make another deposit using method overloading
        account.deposit(200.00, "Monthly Savings");

        // Withdraw money
        account.withdraw(300.00);

        // Display final balance
        account.displayBalance();
    }
}