
public class CheckingAccount extends Account {

    private double overdraftLimit;

    
    public CheckingAccount(String accountNumber,
                           String accountHolder,
                           double balance,
                           String pin,
                           double overdraftLimit) {

        super(accountNumber, accountHolder, balance, pin);

        this.overdraftLimit = overdraftLimit;
    }

    
    @Override
    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be positive."
            );
        }

        if (amount > balance + overdraftLimit) {
            throw new InsufficientFundsException(
                "Overdraft limit exceeded!"
            );
        }

        balance -= amount;

        System.out.println("Withdrawal successful!");
        System.out.println("Remaining Balance: " + balance);
    }

    
    public double getOverdraftLimit() {
        return overdraftLimit;
    }
}

