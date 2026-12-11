// Exercise 10 - Multiple Interfaces Implementation

interface Swimable {
    void swim();
}

interface DuckFlyable {
    void fly();
}

class Duck implements Swimable, DuckFlyable {
    @Override
    public void swim() {
        System.out.println("Duck is swimming.");
    }

    @Override
    public void fly() {
        System.out.println("Duck is flying.");
    }
}

public class Exercise10 {
    public static void main(String[] args) {
        Duck duck = new Duck();
        duck.swim();
        duck.fly();
    }
}
