package week_4;

import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter marks (0-100): ");
            int marks = Integer.parseInt(sc.nextLine().trim());
            if (marks < 0 || marks > 100) {
                throw new IllegalArgumentException("Marks out of range: " + marks);
            }
            System.out.println("Valid marks: " + marks);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input. " + e.getMessage());
        }
    }
}