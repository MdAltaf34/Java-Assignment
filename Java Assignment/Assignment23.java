class Vehicle {
    Vehicle() {
        System.out.println("Vehicles has wheels...");
    }
}

class Bike extends Vehicle {
    Bike() {
        super();
        System.out.println("It has two wheels!.");
        System.out.println("Some famous bike company is Hero,Honda,Yamaha");
    }
}

public class Assignment23 {
    public static void main(String[] args) {
        Bike b = new Bike();
    }
}