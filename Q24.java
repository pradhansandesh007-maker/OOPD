package week_4;

public class Q24 {
    public static void main(String[] args) {
        String[] records = {"100", "250", "oops", "400"};
        int total = 0, failed = 0;

        for (String record : records) {
            try {
                total += Integer.parseInt(record);
            } catch (NumberFormatException e) {
                failed++;
                System.out.println("Skipped invalid record: " + record);
            } finally {
                System.out.println("Processed: " + record);
            }
        }
        System.out.println("Total = " + total + ", Failed = " + failed);
    }
}