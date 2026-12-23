package week_2;


class Person {
    void displayInfo() {
        System.out.println("Person information displayed.");
    }
}

class Employee extends Person {
    void displayRole() {
        System.out.println("Role: Employee");
    }
}

class Manager extends Employee {
    void displayDepartment() {
        System.out.println("Department: IT");
    }
}

public class Example2 {
    public static void main(String[] args) {
        Manager m = new Manager();

        m.displayInfo();
        m.displayRole();
        m.displayDepartment();
    }
}
