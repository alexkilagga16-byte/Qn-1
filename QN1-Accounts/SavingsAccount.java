public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accNo, double bal, double rate) {
        super(accNo, bal);
        this.interestRate = rate;
    }

    @Override
    public void deposit(double amount) {
        this.balance += amount;
    }

    public double addinterest() { balance += balance * interestRate; return balance; }
        return interestRate/100; }
    }
}
