// Customer.java
 import java.util.ArrayList;
 import java.util.List;
public class Customer {
    private String name;
    private List<Account> accounts;
    public Customer(String name) {
        this.name = name;
    accounts = new ArrayList<>();

    }
    public void addAccount (Account account) {
        accounts.add(account);
        public double totalworth() {
            double total = 0;
            for (Account account : accounts) {
                total += account.getBalance();
            }
            return total;
        }
    }



