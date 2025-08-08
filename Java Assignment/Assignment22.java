class Vehicle {
    void properties() {
        System.out.println("Vehicles has wheels...");
    }
}

class Bike extends Vehicle {
    void properties() {
        System.out.println("It has two wheels.");
        System.out.println("Some famous bike company is Hero,Honda,Yamaha");
    }
}

class Car extends Vehicle {
    void properties() {
        System.out.println("It has four wheels");
        System.out.println("Some famous car company are BMW,Toyota,Volvo");
    }
}

public class Assignment22 {
    public static void main(String[] args) {
        Car c1 = new Car();
        Bike b1 = new Bike();
        b1.properties();
        c1.properties();
    }
}