package week_4;

public class Q20 {
    static void loadData() throws Exception {
        try {
            Integer.parseInt("xyz");
        } catch (NumberFormatException cause) {
            throw new Exception("Failed to load data", cause);
        }
    }

    public static void main(String[] args) {
        try {
            loadData();
        } catch (Exception e) {
            System.out.println("Message: " + e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}