class SavingsAccount {
    public static double annualInterestRate;
    private double savingsBalance;

    public SavingsAccount(double balance, double rate) {
        modifyInterestRate(rate); 
        setBalance(balance);
    }

    public double calculateMonthlyInterest() {
        double interestRate = savingsBalance * (annualInterestRate / 12);
        savingsBalance += interestRate;
        return interestRate;
    }
    public void setBalance(double balance) {
        this.savingsBalance=balance;
    }
    public static void modifyInterestRate(double newRate) {
        annualInterestRate = newRate;
    }
    
    public double getSavBal() {
        return savingsBalance;
    }
}

class SavingsAccountTest {
    public static void main(String[] args) {
        SavingsAccount saver1 = new SavingsAccount(2000, 0.04);
        SavingsAccount saver2 = new SavingsAccount(3000, 0.04);
        saver1.calculateMonthlyInterest();
        saver2.calculateMonthlyInterest();
        System.out.printf("New balance of saver1: $%.3f\n", saver1.getSavBal());
        System.out.printf("New balance of saver2: $%.3f\n", saver2.getSavBal());
        SavingsAccount.modifyInterestRate(0.05);
        saver1.calculateMonthlyInterest();
        saver2.calculateMonthlyInterest();
        System.out.println("After the interest is 5%");
        System.out.printf("New balance of saver1: $%.3f\n", saver1.getSavBal());
        System.out.printf("New balance of saver2: $%.3f\n", saver2.getSavBal());
    }
}


