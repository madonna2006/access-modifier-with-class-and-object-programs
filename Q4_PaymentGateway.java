// Q4: Payment Gateway - Payment, CreditCardPayment, UpiPayment, NetBankingPayment

class Payment {
    private String transactionId;
    private double amount;
    private String status;

    public Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.status = "PENDING";
    }

    protected String getTransactionId() { return transactionId; }
    protected double getAmount() { return amount; }
    protected String getStatus() { return status; }
    protected void setStatus(String status) { this.status = status; }

    public void processPayment() {
        System.out.println("Processing generic payment of Rs." + amount);
        setStatus("SUCCESS");
    }

    public void displayReceipt() {
        System.out.println("Transaction ID : " + transactionId);
        System.out.printf("Amount         : Rs.%.2f%n", amount);
        System.out.println("Status         : " + status);
    }
}

class CreditCardPayment extends Payment {
    private String cardHolderName;
    private String maskedCardNumber;
    private String bankName;

    public CreditCardPayment(String transactionId, double amount,
                              String cardHolderName, String cardNumber, String bankName) {
        super(transactionId, amount);
        this.cardHolderName = cardHolderName;
        this.maskedCardNumber = "XXXX-XXXX-XXXX-" + cardNumber.substring(cardNumber.length() - 4);
        this.bankName = bankName;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing Credit Card payment for " + cardHolderName
                + " via " + bankName + " [" + maskedCardNumber + "]");
        setStatus("SUCCESS");
        System.out.println("Payment of Rs." + getAmount() + " successful.");
    }

    @Override
    public void displayReceipt() {
        System.out.println("--- Credit Card Receipt ---");
        super.displayReceipt();
        System.out.println("Card Holder    : " + cardHolderName);
        System.out.println("Card Number    : " + maskedCardNumber);
        System.out.println("Bank           : " + bankName);
    }
}

class UpiPayment extends Payment {
    private String upiId;
    private String upiApp;

    public UpiPayment(String transactionId, double amount, String upiId, String upiApp) {
        super(transactionId, amount);
        this.upiId = upiId;
        this.upiApp = upiApp;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing UPI payment via " + upiApp + " [" + upiId + "]");
        setStatus("SUCCESS");
        System.out.println("UPI Payment of Rs." + getAmount() + " successful.");
    }

    @Override
    public void displayReceipt() {
        System.out.println("--- UPI Payment Receipt ---");
        super.displayReceipt();
        System.out.println("UPI ID         : " + upiId);
        System.out.println("App            : " + upiApp);
    }
}

class NetBankingPayment extends Payment {
    private String bankName;
    private String accountNumber;

    public NetBankingPayment(String transactionId, double amount, String bankName, String accountNumber) {
        super(transactionId, amount);
        this.bankName = bankName;
        this.accountNumber = "XX" + accountNumber.substring(accountNumber.length() - 4);
    }

    @Override
    public void processPayment() {
        System.out.println("Processing Net Banking payment via " + bankName + " [Account: " + accountNumber + "]");
        setStatus("SUCCESS");
        System.out.println("Net Banking Payment of Rs." + getAmount() + " successful.");
    }

    @Override
    public void displayReceipt() {
        System.out.println("--- Net Banking Receipt ---");
        super.displayReceipt();
        System.out.println("Bank           : " + bankName);
        System.out.println("Account        : " + accountNumber);
    }
}

public class Q4_PaymentGateway {
    public static void main(String[] args) {
        Payment[] payments = {
            new CreditCardPayment("TXN001", 4999, "Alice", "1234567890123456", "HDFC"),
            new UpiPayment("TXN002", 799, "bob@oksbi", "Google Pay"),
            new NetBankingPayment("TXN003", 12000, "ICICI Bank", "9876543210")
        };

        for (Payment payment : payments) {
            payment.processPayment(); // polymorphic call
            payment.displayReceipt();
            System.out.println();
        }
    }
}
