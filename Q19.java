package week_4;

import java.util.Scanner;

public class Q19 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.print("Enter a positive number: ");
                if (!sc.hasNextLine()) break;
                try {
                    int n = Integer.parseInt(sc.nextLine().trim());
                    if (n <= 0) throw new IllegalArgumentException();
                    System.out.println("You entered " + n);
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Not a number. Try again.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Must be positive. Try again.");
                }
            }
        }
    }
}