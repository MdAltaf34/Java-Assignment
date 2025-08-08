abstract class Animal {
    public abstract void sound();
}

class Dog extends Animal {
    public void sound() {
        System.out.println("Woof.");
    }
}

class Cat extends Animal {
    public void sound() {
        System.out.println("Meow.");
    }
}

public class Assignment21 {
    public static void main(String[] args) {
        Animal dog = new Dog();
        Animal cat = new Cat();
        dog.sound();
        cat.sound();
    }
}