
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String transactionType;
    private double amount;
    private double balanceAfterTransaction;
    private LocalDateTime transactionTime;

    
    public Transaction(String transactionType,
                       double amount,
                       double balanceAfterTransaction) {

        this.transactionType = transactionType;
        this.amount = amount;
        this.balanceAfterTransaction = balanceAfterTransaction;

        this.transactionTime = LocalDateTime.now();
    }

    
    public void displayTransaction() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("Transaction Type: " + transactionType);
        System.out.println("Amount: " + amount);
        System.out.println("Balance After Transaction: "
                           + balanceAfterTransaction);

        System.out.println("Date and Time: "
                           + transactionTime.format(formatter));

        System.out.println("--------------------------------");
    }
}
