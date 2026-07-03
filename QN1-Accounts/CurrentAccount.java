public class CurrentAccount // CurrentAccount.java
public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accNo, double bal, double limit) {
        super(accNo, bal);
        this.overdraftLimit = limit;
    }

    @Override
    public void deposit(double amount) {
        this.balance += amount;
    }

    public boolean withdraw(double amount) {
        if (balance - amount >= -overdraftLimit) {
            balance -= amount;
            return true;
        } else {
            return false; // Withdrawal exceeds overdraft limit
        }
    }
    
}
