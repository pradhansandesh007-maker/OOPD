package week_4;

import java.util.InputMismatchException;
import java.util.Scanner;

class NegativeNumberException extends Exception {
    NegativeNumberException(String message) { super(message); }
}

public class Q6 {
    static void check(int n) throws NegativeNumberException {
        if (n < 0) throw new NegativeNumberException("Negative number: " + n);
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            int n = sc.nextInt();
            check(n);
            System.out.println("Accepted: " + n);
        } catch (NegativeNumberException e) {
            System.out.println(e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("That is not a valid integer.");
        }
    }
}