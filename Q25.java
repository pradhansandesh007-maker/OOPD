package week_4;

public class Q25 {
    static void useThrow(int age) {
        if (age < 0) throw new IllegalArgumentException("Age cannot be negative");
    }

    static void useThrows() throws InterruptedException, ClassNotFoundException {
        Thread.sleep(100);
        Class.forName("NoSuchClass");
    }

    public static void main(String[] args) {
        try {
            useThrow(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("From throw: " + e.getMessage());
        }

        try {
            useThrows();
        } catch (InterruptedException | ClassNotFoundException e) {
            System.out.println("From throws: " + e);
        }
    }
}