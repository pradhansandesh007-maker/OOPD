package week_4;

public class Q14 {
    public static void main(String[] args) {
        String[] inputs = {"5", "0", "abc"};
        for (String input : inputs) {
            try {
                System.out.println("100 / " + input + " = " + 100 / Integer.parseInt(input));
            } catch (ArithmeticException | NumberFormatException e) {
                System.out.println("Bad input '" + input + "': " + e.getClass().getSimpleName());
            }
        }
    }
}