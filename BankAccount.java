/**
 * Represents a bank account with basic operations like deposit and withdrawal.
 */
public class BankAccount {

    private String owner;
    private String accountNumber;
    private double balance;
    private String accountType; // "Savings" or "Checking"
    private int transactionCount;

    /**
     * Constructor with validation
     */
    public BankAccount(String owner, String accountNumber, String accountType, double initialDeposit) {

        // Validate owner
        if (owner == null || owner.trim().isEmpty()) {
            throw new IllegalArgumentException("Owner name cannot be empty.");
        }

        // Validate account type
        if (!accountType.equalsIgnoreCase("Savings") && 
            !accountType.equalsIgnoreCase("Checking")) {
            throw new IllegalArgumentException("Account type must be Savings or Checking.");
        }

        // Validate initial deposit
        if (initialDeposit < 0) {
            throw new IllegalArgumentException("Initial deposit cannot be negative.");
        }

        this.owner = owner;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = initialDeposit;
        this.transactionCount = 0;
    }

    // Getters
    public String getOwner() { return owner; }
    public String getAccountNumber() { return accountNumber; }
    public String getAccountType() { return accountType; }
    public double getBalance() { return balance; }
    public int getTransactionCount() { return transactionCount; }

    /**
     * Setter for owner with validation
     */
    public void setOwner(String owner) {
        if (owner == null || owner.trim().isEmpty()) {
            System.out.println("Invalid owner name.");
            return;
        }
        this.owner = owner;
    }

    /**
     * Deposit method
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit must be positive.");
            return;
        }

        balance += amount;
        transactionCount++;
        System.out.println("Deposited: " + amount);
    }

    /**
     * Withdraw method
     */
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal must be positive.");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return;
        }

        balance -= amount;
        transactionCount++;
        System.out.println("Withdrawn: " + amount);
    }

    public void displayBalance() {
        System.out.println("Current Balance: " + balance);
        System.out.println();
    }
    /**
     * Check if account is high value
     */
    public boolean isHighValue() {
        return balance >= 100000;
    }

    /**
     * Display account summary
     */
    public void displaySummary() {
        System.out.println("\n=== ACCOUNT SUMMARY ===");
        System.out.println("Owner: " + owner);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
        System.out.println("Transactions: " + transactionCount);
        System.out.println("High Value Account: " + (isHighValue() ? "YES" : "NO"));
    }
}