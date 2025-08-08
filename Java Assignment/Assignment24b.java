class Referance {
    int number = 100;

    void change(Referance r1) {
        number += 10;
    }

    void print() {
        System.out.println(number);
    }
}

public class Assignment24b {
    public static void main(String[] args) {
        Referance r = new Referance();
        r.print();
        r.change(r);
        r.print();
    }
}