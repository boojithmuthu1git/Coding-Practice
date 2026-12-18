public class BankAccount {
    static double annualInterestRate = 6.0;

    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    double calculateInterest() {
        return balance * annualInterestRate / 100;
    }

    static double calculateInterestFor(double amount) {
        return amount * annualInterestRate / 100;
    }

    void display() {
        System.out.printf("Account: %d, Balance: %.2f, Interest: %.2f%n",
                accountNumber, balance, calculateInterest());
    }

    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(5001, 10000);
        BankAccount a2 = new BankAccount(5002, 25000);

        System.out.println("Initial rate: " + annualInterestRate + "%");
        a1.display();
        a2.display();

        annualInterestRate = 7.5;
        System.out.println("\\nRevised rate: " + annualInterestRate + "%");
        a1.display();
        a2.display();

        System.out.printf("Interest on Rs. 5000 without an account object: %.2f%n",
                calculateInterestFor(5000));
    }
}
