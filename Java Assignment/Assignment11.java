class Point {
    private int x, y;

   public Point() {
    }

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setXY(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void display() {
        System.out.println("X is: " + getX()+ " Y is: " + getY());
        
    }
}

public class Assignment11 {
    public static void main(String[] args) {
        Point p1 = new Point();
        p1.display();
        Point p2 = new Point(5, 10);
        p2.display();
        p1.setX(15);
        p1.setY(20);
        p1.display();
        p2.setXY(25, 30);
        p2.display();
    }
}
