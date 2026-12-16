
public class Customer {

    private String customerId;
    private String customerName;
    private Account account;

    
    public Customer(String customerId, String customerName,
                    Account account) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.account = account;
    }

    
    public String getCustomerId() {
        return customerId;
    }

    
    public String getCustomerName() {
        return customerName;
    }

    
    public Account getAccount() {
        return account;
    }

    
    public void displayCustomerDetails() {

        System.out.println("\n----- Customer Details -----");
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);

        account.displayAccountDetails();
    }
}

