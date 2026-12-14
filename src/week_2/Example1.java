package week_2;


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

public class Example1 {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
    }
}
