// Exercise 6 - Access the Parent Class Method

class SuperVehicle {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class SuperCar extends SuperVehicle {
    @Override
    void start() {
        super.start();
        System.out.println("Car started.");
    }
}

public class Exercise6 {
    public static void main(String[] args) {
        SuperCar car = new SuperCar();
        car.start();
    }
}
