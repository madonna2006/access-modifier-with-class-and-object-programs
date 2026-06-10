// Q9: Banking Application - Account, SavingsAccount, CurrentAccount

class Account {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public Account(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    protected double getBalance() { return balance; }

    protected void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Deposited Rs.%.2f | New Balance: Rs.%.2f%n", amount, balance);
        }
    }

    protected void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.printf("Withdrawn Rs.%.2f | New Balance: Rs.%.2f%n", amount, balance);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    public double calculateInterest() {
        return 0;
    }

    public void displayAccountDetails() {
        System.out.println("Account No    : " + accountNumber);
        System.out.println("Holder        : " + accountHolder);
        System.out.printf("Balance       : Rs.%.2f%n", balance);
        System.out.printf("Interest Earned: Rs.%.2f%n", calculateInterest());
    }
}

class SavingsAccount extends Account {
    private double interestRate; // annual %
    private double minimumBalance;

    public SavingsAccount(String accountNumber, String accountHolder, double initialBalance,
                          double interestRate, double minimumBalance) {
        super(accountNumber, accountHolder, initialBalance);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    @Override
    public double calculateInterest() {
        return getBalance() * (interestRate / 100);
    }

    @Override
    protected void withdraw(double amount) {
        if (getBalance() - amount < minimumBalance) {
            System.out.println("Cannot withdraw! Minimum balance of Rs." + minimumBalance + " must be maintained.");
        } else {
            super.withdraw(amount);
        }
    }

    @Override
    public void displayAccountDetails() {
        System.out.println("--- Savings Account ---");
        super.displayAccountDetails();
        System.out.println("Interest Rate : " + interestRate + "% p.a.");
        System.out.println("Min. Balance  : Rs." + minimumBalance);
    }
}

class CurrentAccount extends Account {
    private double overdraftLimit;
    private double transactionFeePerWithdrawal;

    public CurrentAccount(String accountNumber, String accountHolder, double initialBalance,
                          double overdraftLimit, double transactionFeePerWithdrawal) {
        super(accountNumber, accountHolder, initialBalance);
        this.overdraftLimit = overdraftLimit;
        this.transactionFeePerWithdrawal = transactionFeePerWithdrawal;
    }

    @Override
    public double calculateInterest() {
        return 0; // No interest on current accounts
    }

    @Override
    protected void withdraw(double amount) {
        if (amount <= getBalance() + overdraftLimit) {
            super.withdraw(amount + transactionFeePerWithdrawal);
            System.out.println("Transaction fee of Rs." + transactionFeePerWithdrawal + " applied.");
        } else {
            System.out.println("Exceeds overdraft limit of Rs." + overdraftLimit);
        }
    }

    @Override
    public void displayAccountDetails() {
        System.out.println("--- Current Account ---");
        super.displayAccountDetails();
        System.out.println("Overdraft Limit: Rs." + overdraftLimit);
        System.out.println("Transaction Fee: Rs." + transactionFeePerWithdrawal + " per withdrawal");
    }
}

public class Q9_BankingApplication {
    public static void main(String[] args) {
        Account[] accounts = {
            new SavingsAccount("SA001", "Alice", 50000, 4.5, 1000),
            new CurrentAccount("CA001", "Bob Enterprises", 20000, 10000, 25)
        };

        for (Account account : accounts) {
            account.displayAccountDetails();
            account.deposit(5000);
            account.withdraw(3000);
            System.out.println();
        }
    }
}
