package week_4;

public class Q11 {
    static void divide(int a, int b) {
        try {
            System.out.println("Result: " + a / b);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("finally block executed");
        }
    }

    public static void main(String[] args) {
        divide(10, 2);
        divide(10, 0);
    }
}