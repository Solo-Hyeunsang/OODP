// Exercise 12 - Handling Default Method Conflicts

interface InterfaceA {
    default void show() {
        System.out.println("Default method from interface A.");
    }
}

interface InterfaceB {
    default void show() {
        System.out.println("Default method from interface B.");
    }
}

class C implements InterfaceA, InterfaceB {
    @Override
    public void show() {
        InterfaceA.super.show();
        InterfaceB.super.show();
        System.out.println("Conflict resolved in class C.");
    }
}

public class Exercise12 {
    public static void main(String[] args) {
        C objectC = new C();
        objectC.show();
    }
}
