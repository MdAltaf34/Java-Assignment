class Referance {
    int number = 100;

    void change(int number) {
        number += 10;
    }

    void print() {
        System.out.println(number);
    }
}

public class Assignment24a {
    public static void main(String[] args) {
        Referance r = new Referance();
        r.print();
        r.change(100);
        r.print();
    }
}