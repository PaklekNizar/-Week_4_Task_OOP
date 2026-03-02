package Banking;

public class Account {
    String number;
    Customer owner;
    double balance;

    public Account(String n, Customer o, double d) {
        number = n;
        owner = o;
        balance = d;
    }

    public void deposit(double a) {
        if (a > 0) balance += a;
    }

    public boolean withdraw(double a) {
        if (a > 0 && a <= balance) {
            balance -= a;
            return true;
        }
        return false;
    }
}