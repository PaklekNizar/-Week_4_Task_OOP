package Banking;

import java.util.*;

public class Customer {
    int id;
    String first, last;
    ArrayList<Account> accounts = new ArrayList<>();

    public Customer(int id, String f, String l) {
        this.id = id;
        this.first = f;
        this.last = l;
    }

    public String details() {
        return "ID:" + id + " Name:" + first + " " + last + 
            " Accounts:" + accounts.size();
    }

    public String toString() {
        return details();
    }
}