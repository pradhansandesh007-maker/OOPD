package week_4;

import java.util.Scanner;

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) { super(message); }
}

public class Q18 {
    static void validate(int age) throws InvalidAgeException {
        if (age < 18) throw new InvalidAgeException("Age must be 18 or above. Given: " + age);
        System.out.println("Eligible.");
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter age: ");
            validate(Integer.parseInt(sc.nextLine().trim()));
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Age must be a whole number.");
        }
    }
}