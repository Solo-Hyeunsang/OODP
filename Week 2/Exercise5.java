// Exercise 5 - Access the Parent Class Constructor

class ConstructorAnimal {
    ConstructorAnimal() {
        System.out.println("Animal created");
    }
}

class ConstructorDog extends ConstructorAnimal {
    ConstructorDog() {
        super();
        System.out.println("Dog created");
    }
}

public class Exercise5 {
    public static void main(String[] args) {
        ConstructorDog dog = new ConstructorDog();
    }
}
