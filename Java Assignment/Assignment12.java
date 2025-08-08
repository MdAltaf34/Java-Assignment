import java.util.*;

class Number {
    private double number;
    
    public Number(double n){
        setNum(n);
    }
    public void setNum(Double num) {
        this.number = num;
    }

    public boolean isZero() {
        if (number == 0)
            return true;
        else
            return false;
    }

    public boolean isPositive() {
        if (number > 0.00)
            return true;
        return false;
    }

    public boolean isNegative() {
        return !(isPositive());
    }

    public boolean isOdd() {
        if (number % 2 == 0)
            return false;
        return true;
    }

    public boolean isEven() {
        return !(isOdd());
    }

    public boolean isPrime() {
        for (int i = 2; i < Math.sqrt(number); i++) {
            if (number % i == 0)
                return false;
        }
        return true;
    }

    public double factorial() {
        double fact = 1;
        for (double i = 1; i<=number; i++)
            fact *= i;
        return fact;
    }

    public double getSqrt() {
        return Math.sqrt(number);
    }

    public double getSqr() {
        return number * number;
    }

    public double getSumdigit() {
        double ans = 0;
        double newnumber = number;
        while (newnumber!=0) {
            double rem = newnumber % 10;
            ans += rem;
            newnumber /= 10;
        }
        return ans;
    }

    public double getReverse() {
        long reverse = 0, newnumber = (long) number;
        while (newnumber != 0) {
            long rem = newnumber % 10;
            reverse = reverse * 10 + rem;
            newnumber /= 10;
        }
        return reverse;
    }
    public void listFactor() {
        System.out.print("Factors are : ");
        for (int i = 1; i <= number; i++) {
            if(number%i==0){
                System.out.print(i+" ");
            }
        }
        System.out.println();
        
    }
    public void dispBinary() {
        long lg = (long) number;
        System.out.println("In binary : "+Long.toBinaryString(lg));
    }
}

public class Assignment12 {
    public static void main(String[] args) {
        double a;
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number: ");
        a= s.nextDouble();
        Number n = new Number(a);
        n.listFactor();
        n.dispBinary();
        s.close();
    }
}
