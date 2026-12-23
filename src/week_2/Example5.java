package week_2;

class Animal5 {
    Animal5() {
        System.out.println("Animal created");
    }
}

class Dog5 extends Animal5 {
    Dog5() {
        super();
        System.out.println("Dog created");
    }
}

public class Example5 {
    public static void main(String[] args) {
        Dog5 d = new Dog5();
    }
}