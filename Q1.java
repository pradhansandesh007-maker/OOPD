package week_4;

public class Q1 {
    static void recurse() { recurse(); }

    public static void main(String[] args) {
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }

        try {
            recurse();
        } catch (StackOverflowError e) {
            System.out.println("Error occurred: " + e.getClass().getSimpleName());
        }
        System.out.println("Program ends.");
    }
}