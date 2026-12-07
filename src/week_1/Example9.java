package week_1;

import java.util.Scanner;

public class Example9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius: ");
        double r = sc.nextDouble();
        double area = Math.PI * r * r;
        System.out.println("Area of the circle = " + area);
        sc.close();
    }
}