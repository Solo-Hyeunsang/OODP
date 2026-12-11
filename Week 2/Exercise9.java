// Exercise 9 - Basic Interface Implementation

interface RunnableExercise {
    void run();
}

class Car implements RunnableExercise {
    @Override
    public void run() {
        System.out.println("Car is running.");
    }
}

public class Exercise9 {
    public static void main(String[] args) {
        Car car = new Car();
        car.run();
    }
}
