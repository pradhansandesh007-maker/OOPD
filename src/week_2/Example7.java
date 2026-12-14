package week_2;


abstract class Shape {
    abstract double area();
}

class Circle extends Shape {
    double radius = 5;

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    double length = 10;
    double width = 5;

    @Override
    double area() {
        return length * width;
    }
}

public class Example7 {
    public static void main(String[] args) {
        Circle c = new Circle();
        Rectangle r = new Rectangle();

        System.out.println("Circle Area: " + c.area());
        System.out.println("Rectangle Area: " + r.area());
    }
}
