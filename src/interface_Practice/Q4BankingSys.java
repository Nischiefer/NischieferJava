package interface_Practice;
//4. Write a Java programming to create a banking system with three classes - Bank, Account, SavingsAccount,
//and CurrentAccount. The bank should have a list of accounts and methods for adding them. Accounts should 
//be an interface with methods to deposit, withdraw, calculate interest, and view balances. SavingsAccount 
//and CurrentAccount should implement the Account interface and have their own unique methods.
import java.util.ArrayList;
import java.util.List;

// 1. Account Interface
interface Account {
    void deposit(double amount);
    void withdraw(double amount);
    double calculateInterest();
    void viewBalance();
}

// 2. SavingsAccount Implementation
class SavingsAccount implements Account {
    private String accountNumber;
    private double balance;
    private double interestRate; // e.g., 0.05 for 5%

    public SavingsAccount(String accountNumber, double initialBalance, double interestRate) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.interestRate = interestRate;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited Rs. " + amount + " to Savings [" + accountNumber + "]");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew Rs. " + amount + " from Savings [" + accountNumber + "]");
        } else {
            System.out.println("Insufficient balance in Savings [" + accountNumber + "]");
        }
    }

    @Override
    public double calculateInterest() {
        return balance * interestRate;
    }

    @Override
    public void viewBalance() {
        System.out.printf("Savings Account [%s] | Balance: Rs. %.2f | Annual Interest: Rs. %.2f%n",
                accountNumber, balance, calculateInterest());
    }

    // Unique method for SavingsAccount
    public void applyInterest() {
        double interest = calculateInterest();
        balance += interest;
        System.out.printf("Interest of Rs. %.2f added to Savings [%s]%n", interest, accountNumber);
    }
}

// 3. CurrentAccount Implementation
class CurrentAccount implements Account {
    private String accountNumber;
    private double balance;
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, double initialBalance, double overdraftLimit) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited Rs. " + amount + " to Current [" + accountNumber + "]");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && (balance + overdraftLimit) >= amount) {
            balance -= amount;
            System.out.println("Withdrew Rs. " + amount + " from Current [" + accountNumber + "]");
        } else {
            System.out.println("Overdraft limit exceeded in Current [" + accountNumber + "]");
        }
    }

    @Override
    public double calculateInterest() {
        // Current accounts typically earn 0% interest
        return 0.0;
    }

    @Override
    public void viewBalance() {
        System.out.printf("Current Account [%s] | Balance: Rs. %.2f | Overdraft Limit: Rs. %.2f%n",
                accountNumber, balance, overdraftLimit);
    }

    // Unique method for CurrentAccount
    public void setOverdraftLimit(double newLimit) {
        this.overdraftLimit = newLimit;
        System.out.println("Updated overdraft limit for Current [" + accountNumber + "] to Rs. " + newLimit);
    }
}

// 4. Bank Class (Aggregation: Bank HAS-A list of Accounts)
class Bank {
    private String bankName;
    private List<Account> accounts;

    public Bank(String bankName) {
        this.bankName = bankName;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public void displayAllAccounts() {
        System.out.println("\n=== " + bankName + " - Account Summary ===");
        for (Account acc : accounts) {
            acc.viewBalance();
        }
        System.out.println("===========================================");
    }
}

// 5. Main Class
public class Q4BankingSys {
    public static void main(String[] args) {
        Bank bank = new Bank("Nepal Rastra Commercial Bank");

        // Create accounts
        SavingsAccount savings = new SavingsAccount("SAV-101", 10000.0, 0.05);
        CurrentAccount current = new CurrentAccount("CUR-202", 5000.0, 3000.0);

        // Add accounts to the bank
        bank.addAccount(savings);
        bank.addAccount(current);

        // Perform transactions
        savings.deposit(2000.0);
        savings.applyInterest(); // Unique SavingsAccount method

        current.withdraw(7000.0); // Uses overdraft limit
        current.setOverdraftLimit(5000.0); // Unique CurrentAccount method

        // View all accounts through Bank
        bank.displayAllAccounts();
    }
}
