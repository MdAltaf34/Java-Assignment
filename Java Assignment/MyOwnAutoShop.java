class Car {
    int speed;
    double regularPrice;
    String color;

    Car(int speed, double regularPrice, String color) {
        this.speed = speed;
        this.regularPrice = regularPrice;
        this.color = color;
    }

    public double getSalePrice() {
        return regularPrice;
    }
}

class Truck extends Car {
    int weigth;

    Truck(int speed, double regularPrice, String color, int weigth) {
        super(speed, regularPrice, color);
        this.weigth = weigth;
    }

    public double getSalePrice() {
        return regularPrice;
    }
}

class Sedan extends Car {
    int length;

    Sedan(int speed, double regularPrice, String color, int length) {
        super(speed, regularPrice, color);
        this.length = length;
    }

    public double getSalePrice() {
        return regularPrice;
    }
}




public class MyOwnAutoShop {
    public static void main(String[] args) {
        Truck t = new Truck(150, 500000.0, "Yellow", 500);
        Sedan s1 = new Sedan(120, 1000000.0, "Black", 25);
        Sedan s2 = new Sedan(180, 2000000.0, "Gold", 35);
        Car c = new Car(180, 500000.0, "White");
        System.out.println("Price of Truck is " + t.getSalePrice()+" only");
        System.out.println("Price of Sedan is " + s1.getSalePrice() + " only");
        System.out.println("Price of Sedan verion 2.0 is " + s2.getSalePrice() + " only");
        System.out.println("Price of Car is " + c.getSalePrice() + " only");
    }
}
