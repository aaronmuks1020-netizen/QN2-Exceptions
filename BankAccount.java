public class BankAccount {

    private double balance = 1000.0;

    public void withdraw(double amount) throws InsufficientFundsException {

        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient balance.");
        }

        balance -= amount;
        System.out.println("Withdrawal successful.");
        System.out.println("Remaining balance: " + balance);
    }

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        try {
            account.withdraw(1200);
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }
}