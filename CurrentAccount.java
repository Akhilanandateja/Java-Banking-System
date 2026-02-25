public class CurrentAccount extends Account {

    private static final double OVERDRAFT_LIMIT = 5000;

    @Override
    public boolean withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return false;
        }

        if (balance - amount < -OVERDRAFT_LIMIT) {
            System.out.println("Overdraft limit exceeded.");
            return false;
        }

        balance -= amount;
        transactions.add(new Transaction(TransactionType.WITHDRAW, amount));

        System.out.println("Withdrawal successful.");
        return true;
    }
}