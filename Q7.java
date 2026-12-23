package week_4;

import java.util.Scanner;

public class Q7 {
    public static void main(String[] args) {
        int[] marks = {80, 90, 70};
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter index and divisor: ");
            int index = Integer.parseInt(sc.next());
            int divisor = Integer.parseInt(sc.next());
            System.out.println("Result: " + marks[index] / divisor);
        } catch (NumberFormatException e) {
            System.out.println("Please enter whole numbers only.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index must be from 0 to 2.");
        } catch (ArithmeticException e) {
            System.out.println("Divisor cannot be zero.");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e);
        }
    }
}