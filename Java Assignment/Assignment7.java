import java.util.*;

class Account {
    private double balance;

    public Account(double b) {
        if (b > 0.0)
            balance = b;
    }

    public void credit(double a) {
        balance += a;
    }

    public void debit(double d) {
        if (d > balance) {
            d = 0.0;
            System.out.println("Debit amount exceeded account balance.");
        }
        balance -= d;
    }

    public double getBalance() {
        return balance;
    }
}

public class Assignment7 {
    public static void main(String[] args) {
        Account a = new Account(1000.00);
        System.out.printf("Balance is: %.2ftk\n", a.getBalance());
        Scanner s = new Scanner(System.in);
        System.out.print("Enter deposit amount: ");
        double depositAmount = s.nextDouble();
        a.credit(depositAmount);
        System.out.print("Enter debit amount: ");
        double debitAmount = s.nextDouble();
        a.debit(debitAmount);
        System.out.printf("Balance is: %.2ftk\n", a.getBalance());
        s.close();
    }
}
