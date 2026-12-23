package week_4;

public class Q16 {
    static void process() {
        try {
            System.out.println(10 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Logged in process()");
            throw e;
        }
    }

    public static void main(String[] args) {
        try {
            process();
        } catch (ArithmeticException e) {
            System.out.println("Handled again in main: " + e.getMessage());
        }
    }
}