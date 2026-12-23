package week_4;

public class Q12 {
    static int fromTry() {
        try {
            return 1;
        } finally {
            System.out.println("finally runs before return from try");
        }
    }

    static int fromCatch() {
        try {
            throw new RuntimeException();
        } catch (RuntimeException e) {
            return 2;
        } finally {
            System.out.println("finally runs before return from catch");
        }
    }

    public static void main(String[] args) {
        System.out.println("Returned: " + fromTry());
        System.out.println("Returned: " + fromCatch());
    }
}