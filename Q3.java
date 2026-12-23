package week_4;

public class Q3 {
    static void show(Class<?> type) {
        String chain = type.getSimpleName();
        for (Class<?> c = type.getSuperclass(); c != null; c = c.getSuperclass()) {
            chain += " -> " + c.getSimpleName();
        }
        System.out.println(chain);
    }

    public static void main(String[] args) {
        show(StackOverflowError.class);
        show(java.io.FileNotFoundException.class);
        show(ArrayIndexOutOfBoundsException.class);
    }
}