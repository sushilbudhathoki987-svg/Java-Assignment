class BankAccount {
    private String accountNumber;
    private double balance;

    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("Deposited " + amount + " into account " + accountNumber);
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds in account " + accountNumber);
            return;
        }
        balance -= amount;
        System.out.println("Withdrew " + amount + " from account " + accountNumber);
    }

    double getBalance() {
        return balance;
    }

    String getAccountNumber() {
        return accountNumber;
    }

    void setBalance(double balance) {
        this.balance = balance;
    }
}

class SavingsAccount extends BankAccount {
    private double interestRate;
    private static final double MIN_BALANCE = 1000;

    SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    @Override
    void withdraw(double amount) {
        if (getBalance() - amount < MIN_BALANCE) {
            System.out.println("Withdrawal denied. Balance can't drop below " + MIN_BALANCE);
            return;
        }
        super.withdraw(amount);
    }

    void addInterest() {
        double interest = getBalance() * (interestRate / 100);
        setBalance(getBalance() + interest);
        System.out.println("Interest of " + interest + " added to account " + getAccountNumber());
    }

    double getInterestRate() {
        return interestRate;
    }

    void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
}

public class BankSystem {
    public static void main(String[] args) {
        SavingsAccount account = new SavingsAccount("SA-1001", 5000, 4.5);

        System.out.println("Starting balance: " + account.getBalance());

        account.deposit(1500);
        account.addInterest();

        account.withdraw(5000);
        account.withdraw(500);

        System.out.println("Final balance: " + account.getBalance());
    }
}
