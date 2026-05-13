public class Main {
    public static void main(String[] args) {

        BankAccount acc = new BankAccount(
                "Alex", 
                "123456789", 
                "Savings", 
                50000
        );
        acc.displayBalance();
        acc.deposit(20000);
        acc.withdraw(10000);
        acc.deposit(60000);

        acc.displaySummary();
    }
}