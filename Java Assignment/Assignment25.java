class This {
    int x = 1, y = 1;

    This(String s) {
        this(5, 10);
        System.out.println("DONE ");
    }

    This(int a, int b) {
        this.x = a;
        this.y = b;
        System.out.println("Value initializeing constructor has been called :)");
    }

    This ret() {
        return this;
    }

    void print() {
        System.out.println("X is: " + x + "\nY is: " + y);
    }
}

public class Assignment25 {
    public static void main(String[] args) {
        This t1 = new This("CALL");
        t1.ret().print();
    }
}