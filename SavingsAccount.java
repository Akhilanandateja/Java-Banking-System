public class SavingsAccount extends Account {

    private static final double INTEREST_RATE = 0.04;

    public void applyInterest() {

        if (balance <= 0)
            return;

        double interest = balance * INTEREST_RATE;
        balance += interest;

        transactions.add(new Transaction(TransactionType.DEPOSIT, interest));

        System.out.println("Interest applied: " + interest);
    }
}