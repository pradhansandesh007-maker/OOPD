package week_1;

import java.util.Scanner;

public class Example5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of one side: ");
        double side = sc.nextDouble();
        double area = side * side;
        System.out.println("Area of the square = " + area);
        sc.close();
    }
}