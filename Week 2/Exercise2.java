// Exercise 2 - Multilevel Inheritance

class Person {
    void displayInfo() {
        System.out.println("Person information.");
    }
}

class Employee extends Person {
    void displayRole() {
        System.out.println("Employee role.");
    }
}

class Manager extends Employee {
    void displayDepartment() {
        System.out.println("Management department.");
    }
}

public class Exercise2 {
    public static void main(String[] args) {
        Manager manager = new Manager();
        manager.displayInfo();
        manager.displayRole();
        manager.displayDepartment();
    }
}
