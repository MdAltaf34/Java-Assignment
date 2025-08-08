class Shape {
    void draw() {
    }

    void erase() {
    }
}

class Circle extends Shape {
    void draw() {
        System.out.println("Drawing Circle.");
    }

    void erase() {
        System.out.println("Erasing Circle.");
    }
}

class Square extends Shape {
    void draw() {
        System.out.println("Drawing Square.");
    }

    void erase() {
        System.out.println("Erasing Square.");
    }
}

class Triangle extends Shape {
    void draw() {
        System.out.println("Drawing Triangle.");
    }

    void erase() {
        System.out.println("Erasing Triangle.");
    }
}

public class Assignment20 {
    public static void main(String[] args) {
        Shape c = new Circle();
        Shape s = new Square();
        Shape t = new Triangle();
        c.draw();
        c.erase();
        s.draw();
        s.erase();
        t.draw();
        t.erase();
    }
}
