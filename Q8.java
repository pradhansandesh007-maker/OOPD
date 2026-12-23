package week_4;

public class Q8 {
    public static void main(String[] args) {
        try {
            System.out.println("Outer try");
            try {
                System.out.println(10 / 0);
            } catch (ArithmeticException e) {
                System.out.println("Inner catch: " + e.getMessage());
            }

            try {
                String s = null;
                s.length();
            } catch (ArithmeticException e) {
                System.out.println("This does not match.");
            }
        } catch (NullPointerException e) {
            System.out.println("Outer catch: NullPointerException");
        }
    }
}