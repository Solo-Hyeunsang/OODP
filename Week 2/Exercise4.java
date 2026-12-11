// Exercise 4 - Hybrid Inheritance

interface Flyable {
    void fly();
}

class EagleAnimal {
    void eat() {
        System.out.println("Eagle is eating.");
    }
}

class Eagle extends EagleAnimal implements Flyable {
    @Override
    public void fly() {
        System.out.println("Eagle is flying.");
    }
}

public class Exercise4 {
    public static void main(String[] args) {
        Eagle eagle = new Eagle();
        eagle.eat();
        eagle.fly();
    }
}
