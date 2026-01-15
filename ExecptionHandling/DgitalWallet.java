package ExecptionHandling;

public class DgitalWallet {

    static double dailyTotal = 45000;

    static void transact(double amount)
            throws TransactionLimitExceededException {

        if (dailyTotal + amount > 50000) {
            throw new TransactionLimitExceededException(
                "Transaction failed! Daily limit exceeded."
            );
        }
        dailyTotal += amount;
        System.out.println(
            "Transaction successful. Total Today = " + dailyTotal
        );
    }

    public static void main(String[] args) {
        try {
            transact(7000);
        } catch (TransactionLimitExceededException e) {
            System.out.println(e.getMessage());
        }
    }
}
