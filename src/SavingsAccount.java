package src;

public class SavingsAccount extends Account {

    public SavingsAccount(String name, double initialBalance) {
        super(name, initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        System.out.println("Processing withdrawal in SavingsAccount...");
        super.withdraw(amount);
    }
}
