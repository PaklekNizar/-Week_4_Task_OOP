package Banking;

import java.util.*;

public class Bank {
    ArrayList<Customer> customers = new ArrayList<>();
    HashMap<String, Account> accounts = new HashMap<>();
    int custId = 1, accId = 1001;

    public void addCustomer(String f, String l) {
        customers.add(new Customer(custId++, f, l));
    }

    public Customer findCustomerByFirstName(String f) {
        for (Customer c : customers)
            if (c.first.equalsIgnoreCase(f)) return c;
        return null;
    }

    public void deleteCustomer(int id) {
        customers.removeIf(c -> c.id == id);
    }

    public void showCustomers() {
        for (Customer c : customers)
            System.out.println(c);
    }

    public void createAccount(int id, double d) {
        for (Customer c : customers)
            if (c.id == id) {
                String no = "" + accId++;
                Account a = new Account(no, c, d);
                c.accounts.add(a);
                accounts.put(no, a);
            }
    }

    public Account findAccount(String no) {
        return accounts.get(no);
    }

    public void transfer(String from, String to, double amt) {
        Account f = accounts.get(from);
        Account t = accounts.get(to);
        if (f != null && t != null && f.withdraw(amt))
            t.deposit(amt);
    }
}