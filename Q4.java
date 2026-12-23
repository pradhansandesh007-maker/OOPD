package week_4;

public class Q4 {
    public static void main(String[] args) {
        for (int choice = 1; choice <= 3; choice++) {
            try {
                if (choice == 1) {
                    System.out.println(5 / 0);
                } else if (choice == 2) {
                    int[] a = new int[3];
                    System.out.println(a[5]);
                } else {
                    String s = null;
                    System.out.println(s.length());
                }
            } catch (ArithmeticException e) {
                System.out.println("Arithmetic problem: " + e.getMessage());
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Invalid array index: " + e.getMessage());
            } catch (NullPointerException e) {
                System.out.println("Null reference used.");
            }
        }
    }
}