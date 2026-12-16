class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    BankAccount(BankAccount other) {
        this(other.accountNumber, other.holderName, other.balance);
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    SavingsAccount(int accountNumber, String holderName, double balance,
                   double interestRate, double minimumBalance) {
        super(accountNumber, holderName, balance);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Creates a savings account using an exact copy of existing account details.
    SavingsAccount(BankAccount other, double interestRate, double minimumBalance) {
        super(other);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Enter a valid withdrawal amount.");
        } else if (balance - amount < minimumBalance) {
            System.out.println("Withdrawal rejected: minimum balance must be maintained.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful: " + amount);
        }
    }

    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("Interest credited: " + interest);
    }

    @Override
    void display() {
        super.display();
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class BankAccountUpgrade {
    public static void main(String[] args) {
        BankAccount existing = new BankAccount(2001, "Kumar", 10000);
        SavingsAccount savings = new SavingsAccount(existing, 5, 3000);

        savings.withdraw(2000); // Successful: balance becomes 8000.
        savings.withdraw(6000); // Rejected: balance would fall below 3000.
        savings.creditInterest();

        System.out.println("\\nSAVINGS ACCOUNT");
        savings.display();
    }
}