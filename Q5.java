package week_4;
import java.io.FileReader;
import java.io.IOException;

public class Q5 {
    public static void main(String[] args) {
        try (FileReader reader = new FileReader("missing.txt")) {
            System.out.println("File opened.");
        } catch (IOException e) {
            System.out.println("Checked exception: " + e.getMessage());
        }

        try {
            int[] a = {1, 2};
            System.out.println(a[2]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Unchecked exception: " + e.getMessage());
        }
    }
}