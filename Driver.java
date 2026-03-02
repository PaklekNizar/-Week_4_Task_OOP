package Banking;

import java.util.*;

public class Driver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n1.Admin  2.Customer  0.Exit");
            int ch = sc.nextInt(); sc.nextLine();

            if (ch == 1) {
                System.out.println("1.Add 2.Search 3.Delete 4.Show 5.CreateAcc 0.Back");
                int a = sc.nextInt(); sc.nextLine();

                if (a == 1) {
                    System.out.print("First: ");
                    String f = sc.nextLine();
                    System.out.print("Last: ");
                    String l = sc.nextLine();
                    bank.addCustomer(f, l);
                }
                else if (a == 2) {
                    System.out.print("First name: ");
                    Customer c = bank.findCustomerByFirstName(sc.nextLine());
                    System.out.println(c == null ? "Not found" : c.details());
                }
                else if (a == 3) {
                    System.out.print("ID: ");
                    bank.deleteCustomer(sc.nextInt());
                }
                else if (a == 4) {
                    bank.showCustomers();
                }
                else if (a == 5) {
                    System.out.print("Customer ID: ");
                    int id = sc.nextInt();
                    System.out.print("Initial deposit: ");
                    double d = sc.nextDouble();
                    bank.createAccount(id, d);
                }
            }

            else if (ch == 2) {
                System.out.print("Account number: ");
                Account acc = bank.findAccount(sc.nextLine());
                if (acc == null) continue;

                System.out.println("1.Balance 2.Deposit 3.Withdraw 4.Transfer");
                int c = sc.nextInt();

                if (c == 1)
                    System.out.println("Balance: " + acc.balance);

                else if (c == 2)
                    acc.deposit(sc.nextDouble());

                else if (c == 3)
                    acc.withdraw(sc.nextDouble());

                else if (c == 4) {
                    sc.nextLine();
                    System.out.print("Target acc: ");
                    String t = sc.nextLine();
                    System.out.print("Amount: ");
                    bank.transfer(acc.number, t, sc.nextDouble());
                }
            }

            else if (ch == 0) break;
        }
    }
}