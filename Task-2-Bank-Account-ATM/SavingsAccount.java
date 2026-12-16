
public class SavingsAccount extends Account {

    private double interestRate;

    
    public SavingsAccount(String accountNumber,
                          String accountHolder,
                          double balance,
                          String pin,
                          double interestRate) {

        super(accountNumber, accountHolder, balance, pin);

        this.interestRate = interestRate;
    }

    
    public double calculateInterest() {
        return balance * interestRate / 100;
    }

    
    public void addInterest() {

        double interest = calculateInterest();

        balance += interest;

        System.out.println("Interest Added: " + interest);
        System.out.println("Updated Balance: " + balance);
    }

    
    @Override
    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be positive."
            );
        }

        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient balance in savings account!"
            );
        }

        balance -= amount;

        System.out.println("Withdrawal successful!");
        System.out.println("Remaining Balance: " + balance);
    }
}
