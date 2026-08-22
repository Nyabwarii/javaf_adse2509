/**
 * BankAccount class representing a basic bank account with private encapsulation.
 * @author Machuki
 */

class BankAccount {
    // Private attributes to ensure data security and encapsulation
    private String accountNumber;
    private String accountHolder;
    private double balance;

    /**
     * Constructor to initialize account attributes on creation.
     */
    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    /**
     * Depositing method.
     * Ensures deposit amount is positive before updating balance.
     */
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount; // Add deposit amount to balance
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    /**
     * Withdraw method.
     * Checks if requested amount is available before proceeding.
     */
    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount; // Deduct withdrawal amount from balance
            System.out.println("Withdrawal successful.");
            return true;
        } else {
            // Display message if user tries to overdraw
            System.out.println("Insufficient funds.");
            return false;
        }
    }

    /**
     * Displays current account details formatted to 2 decimal places.
     */
    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.printf("Balance: £%.2f\n", balance); // Format balance with currency symbol
    }
}

/**
 * Main class to execute and test the BankAccount class.
 */
public class Main {
    public static void main(String[] args) {
        // Step 1: Create a new BankAccount object (Initial balance £500.00)
        BankAccount account = new BankAccount("1001", "Alice Smith", 500.00);

        // Step 2: Deposit money (£500.00 -> balance becomes £1000.00)
        account.deposit(500.00);

        // Step 3: Execute two withdrawal transactions
        account.withdraw(250.00);  // Successful withdrawal (Balance becomes £750.00)
        account.withdraw(1000.00); // Unsuccessful withdrawal (Insufficient funds)

        System.out.println();
        // Step 4: Display final account details
        account.displayAccountInfo();
    }
}