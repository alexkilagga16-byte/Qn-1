//Statement.java
public interface Statement {
    String generateStatement();

}
// Account.java
public abstract class accountNumber;
protected double balance;
public Account(String accNo, double bal)
{
    this . accountNumber = accNo;
    this . balance = bal;
    
    }
}public String getAccountNumber()
{
    return accountNumber;
}public double getBalance()
{
    return balance;
}public abstract void deposit(double amount);
@Override
public String generateStatement() {
    return "Account Number: " + accountNumber + ", Balance: " + balance;
}
}