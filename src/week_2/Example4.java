package week_2;

interface Flyable4 {
    void fly();
}

class Bird4 implements Flyable4 {
    public void fly() {
        System.out.println("Bird is flying.");
    }
}

class Animal4 {
    void eat() {
        System.out.println("Animal is eating.");
    }
}

class Eagle4 extends Animal4 implements Flyable4 {
    public void fly() {
        System.out.println("Eagle is flying.");
    }
}

public class Example4 {
    public static void main(String[] args) {

        Eagle4 e = new Eagle4();

        e.eat();
        e.fly();
    }
}
