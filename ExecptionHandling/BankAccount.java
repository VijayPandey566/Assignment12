package ExecptionHandling;

public class BankAccount {

    double balance = 5000;

    void withdraw(double amount) throws MinimumBalanceException {

        if (balance - amount < 1000) {
            throw new MinimumBalanceException(
                "Withdrawal denied! Minimum balance of 1000 required."
            );
        }

        balance -= amount;
        System.out.println("Withdrawal successful. Balance = " + balance);
    }

    public static void main(String[] args) {

        BankAccount acc = new BankAccount();

        try {
            acc.withdraw(4500);
        } catch (MinimumBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}
