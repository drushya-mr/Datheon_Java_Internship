
import java.util.ArrayList;
import java.util.Scanner;

public class ATM {

    private Customer customer;
    private ArrayList<Transaction> transactions;
    private Scanner sc;

    // Constructor
    public ATM(Customer customer, Scanner sc) {
        this.customer = customer;
        this.transactions = new ArrayList<>();
        this.sc = sc;
    }

    // Verify customer PIN with 3 attempts
    private void authenticate() throws InvalidPINException {

        int attempts = 3;

        while (attempts > 0) {

            System.out.print("Enter your ATM PIN: ");
            String enteredPIN = sc.nextLine();

            if (customer.getAccount().verifyPIN(enteredPIN)) {

                System.out.println("PIN verified successfully!");
                return;

            } else {

                attempts--;

                System.out.println("Incorrect PIN!");

                if (attempts > 0) {
                    System.out.println(
                            "Attempts remaining: " + attempts
                    );
                }
            }
        }

        throw new InvalidPINException(
                "Maximum PIN attempts exceeded!"
        );
    }

    // Display ATM menu
    public void start() {

        System.out.println("\n===== WELCOME TO ATM =====");

        try {
            authenticate();

        } catch (InvalidPINException e) {
            System.out.println(e.getMessage());
            System.out.println("Access denied!");
            return;
        }

        int choice;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transaction History");
            System.out.println("5. Account Details");
            System.out.println("6. Add Savings Interest");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                choice = -1;
                continue;
            }

            switch (choice) {

                case 1:
                    checkBalance();
                    break;

                case 2:
                    depositMoney();
                    break;

                case 3:
                    withdrawMoney();
                    break;

                case 4:
                    showTransactionHistory();
                    break;

                case 5:
                    customer.displayCustomerDetails();
                    break;

                case 6:
                    addSavingsInterest();
                    break;

                case 0:
                    System.out.println("Thank you for using our ATM!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    // Check balance
    private void checkBalance() {

        System.out.println(
                "Current Balance: "
                + customer.getAccount().getBalance()
        );
    }

    // Deposit money
    private void depositMoney() {

        System.out.print("Enter deposit amount: ");

        try {
            double amount = Double.parseDouble(sc.nextLine());

            customer.getAccount().deposit(amount);

            transactions.add(new Transaction(
                    "Deposit",
                    amount,
                    customer.getAccount().getBalance()
            ));

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid amount.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // Withdraw money
    private void withdrawMoney() {

        System.out.print("Enter withdrawal amount: ");

        try {
            double amount = Double.parseDouble(sc.nextLine());

            customer.getAccount().withdraw(amount);

            transactions.add(new Transaction(
                    "Withdrawal",
                    amount,
                    customer.getAccount().getBalance()
            ));

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid amount.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }

    // Add savings account interest
    private void addSavingsInterest() {

        if (customer.getAccount() instanceof SavingsAccount) {

            SavingsAccount savings =
                    (SavingsAccount) customer.getAccount();

            double interest = savings.calculateInterest();

            savings.addInterest();

            transactions.add(new Transaction(
                    "Interest",
                    interest,
                    savings.getBalance()
            ));

        } else {

            System.out.println(
                    "Interest is available only for Savings Accounts."
            );
        }
    }

    // Display transaction history
    private void showTransactionHistory() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        for (Transaction transaction : transactions) {
            transaction.displayTransaction();
        }
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SELECT ACCOUNT TYPE =====");
        System.out.println("1. Savings Account");
        System.out.println("2. Checking Account");

        System.out.print("Enter your choice: ");

        int choice;

        try {
            choice = Integer.parseInt(sc.nextLine());

        } catch (NumberFormatException e) {
            System.out.println("Invalid account choice!");
            sc.close();
            return;
        }

        Account account;

        if (choice == 1) {

            account = new SavingsAccount(
                    "SA101",
                    "Drushya",
                    10000,
                    "1234",
                    5
            );

        } else if (choice == 2) {

            account = new CheckingAccount(
                    "CA101",
                    "Drushya",
                    10000,
                    "1234",
                    5000
            );

        } else {

            System.out.println("Invalid account choice!");
            sc.close();
            return;
        }

        Customer customer = new Customer(
                "C101",
                "Drushya",
                account
        );

        ATM atm = new ATM(customer, sc);

        atm.start();

        sc.close();
    }
}



