public class BankApp {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(500.00);

        System.out.printf("Balance: $%.2f%n", account.getBalance());

        double[] transactions = {200.00, 400.00, 100.00};

        for (double amount : transactions) {
            try {
                account.withdraw(amount);
                System.out.printf("Withdrew $%.2f. Remaining balance: $%.2f%n",
                        amount, account.getBalance());
            } catch (InsufficientFundsException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}