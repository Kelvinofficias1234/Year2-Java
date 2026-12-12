class BankAccount {
    public String accountHolder;
    public double balance;

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void displayBalance() {
        System.out.println(accountHolder + " Balance: " + balance);
    }
}

public class Exercise44 {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        acc.accountHolder = "Joel";
        acc.balance = 100.0;
        acc.deposit(50.0);
        acc.displayBalance();
    }
}
