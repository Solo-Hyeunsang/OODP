// Exercise 1 - Single Inheritance

class Vehicle {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car started.");
    }
}

public class Exercise1 {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
    }
}
