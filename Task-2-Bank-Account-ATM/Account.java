
public abstract class Account {

    protected String accountNumber;
    protected String accountHolder;
    protected double balance;
    protected String pin;

    
    public Account(String accountNumber, String accountHolder,
                   double balance, String pin) {

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.pin = pin;
    }

    
    public boolean verifyPIN(String enteredPIN) {
        return pin.equals(enteredPIN);
    }

    
    public double getBalance() {
        return balance;
    }

    
    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Amount must be positive."
            );
        }

        balance += amount;

        System.out.println("Deposit successful!");
        System.out.println("Updated Balance: " + balance);
    }

    
    public abstract void withdraw(double amount)
            throws InsufficientFundsException;

    
    public void displayAccountDetails() {

        System.out.println("\n----- Account Details -----");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

