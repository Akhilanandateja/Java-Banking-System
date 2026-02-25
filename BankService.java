import java.util.*;

public class BankService {

    private Bank bank;

    public BankService() {
        this.bank = DataStore.load();
    }

    public void createCustomer(Scanner scanner) {

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Set PIN: ");
        String pin = scanner.nextLine();

        String customerId = bank.generateCustomerId();
        Customer customer = new Customer(customerId, name, pin);

        bank.addCustomer(customer);
        DataStore.save(bank);

        System.out.println("Customer created successfully.");
        System.out.println("Your Customer ID: " + customerId);
    }

    public void login(Scanner scanner) {

        System.out.print("Enter Customer ID: ");
        String id = scanner.nextLine();

        Customer customer = bank.findCustomer(id);

        if (customer == null) {
            System.out.println("Invalid Customer ID.");
            return;
        }

        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();

        if (!customer.authenticate(pin)) {
            System.out.println("Invalid PIN.");
            return;
        }

        customerMenu(scanner, customer);
    }

    private void customerMenu(Scanner scanner, Customer customer) {

        while (true) {

            System.out.println("\n====== CUSTOMER MENU ======");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. View Accounts");
            System.out.println("6. View Transactions");
            System.out.println("7. Check Balance");
            System.out.println("8. Logout");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    createAccount(scanner, customer);
                    break;

                case 2:
                    deposit(scanner, customer);
                    break;

                case 3:
                    withdraw(scanner, customer);
                    break;

                case 4:
                    transfer(scanner, customer);
                    break;

                case 5:
                    viewAccountsWithVerification(scanner, customer);
                    break;

                case 6:
                    viewTransactions(scanner, customer);
                    break;

                case 7:
                    checkBalance(scanner, customer);
                    break;

                case 8:
                    DataStore.save(bank);
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void createAccount(Scanner scanner, Customer customer) {

        System.out.println("1. Savings");
        System.out.println("2. Current");

        int type = scanner.nextInt();
        scanner.nextLine();

        Account account =
                (type == 1) ? new SavingsAccount() : new CurrentAccount();

        customer.addAccount(account);

        System.out.println("Account created: " + account.getAccountNumber());
    }

    private void deposit(Scanner scanner, Customer customer) {

        System.out.print("Account Number: ");
        String accNo = scanner.nextLine();

        Account acc = customer.getAccount(accNo);

        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();

        if (!customer.authenticate(pin)) {
            System.out.println("Invalid PIN.");
            return;
        }

        System.out.print("Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        acc.deposit(amount);
    }

    private void withdraw(Scanner scanner, Customer customer) {

        System.out.print("Account Number: ");
        String accNo = scanner.nextLine();

        Account acc = customer.getAccount(accNo);

        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();

        if (!customer.authenticate(pin)) {
            System.out.println("Invalid PIN.");
            return;
        }

        System.out.print("Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        acc.withdraw(amount);
    }

    private void checkBalance(Scanner scanner, Customer customer) {

        System.out.print("Account Number: ");
        String accNo = scanner.nextLine();

        Account acc = customer.getAccount(accNo);

        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();

        if (!customer.authenticate(pin)) {
            System.out.println("Invalid PIN.");
            return;
        }

        System.out.println("Current Balance: " + acc.getBalance());
    }

    private void viewTransactions(Scanner scanner, Customer customer) {

        System.out.print("Account Number: ");
        String accNo = scanner.nextLine();

        Account acc = customer.getAccount(accNo);

        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();

        if (!customer.authenticate(pin)) {
            System.out.println("Invalid PIN.");
            return;
        }

        acc.printStatement();
    }

    private void viewAccountsWithVerification(Scanner scanner, Customer customer) {

        System.out.print("Enter Customer ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();

        if (!customer.getCustomerId().equals(id) ||
            !customer.getName().equalsIgnoreCase(name) ||
            !customer.authenticate(pin)) {

            System.out.println("Customer verification failed.");
            return;
        }

        customer.printAccounts();
    }

    private void transfer(Scanner scanner, Customer customer) {

        System.out.print("From Account: ");
        String from = scanner.nextLine();

        System.out.print("To Account: ");
        String to = scanner.nextLine();

        System.out.print("Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        Account fromAcc = customer.getAccount(from);
        Account toAcc = bank.findAccount(to);

        if (fromAcc == null || toAcc == null) {
            System.out.println("Invalid account number.");
            return;
        }

        if (fromAcc.withdraw(amount)) {
            toAcc.deposit(amount);
            System.out.println("Transfer successful.");
        }
    }
}