// Exercise 8 - Abstract Class with Concrete Methods

abstract class Appliance {
    void turnOn() {
        System.out.println("Appliance is turned on.");
    }

    abstract void operate();
}

class WashingMachine extends Appliance {
    @Override
    void operate() {
        System.out.println("Washing machine is operating.");
    }
}

public class Exercise8 {
    public static void main(String[] args) {
        WashingMachine washingMachine = new WashingMachine();
        washingMachine.turnOn();
        washingMachine.operate();
    }
}
