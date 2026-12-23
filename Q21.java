package week_4;

import java.io.FileWriter;
import java.io.IOException;

public class Q21 {
    public static void main(String[] args) {
        FileWriter writer = null;
        try {
            writer = new FileWriter("output21.txt");
            writer.write("Data saved safely");
            System.out.println("Written to file.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                    System.out.println("File closed in finally.");
                } catch (IOException e) {
                    System.out.println("Could not close file.");
                }
            }
        }
    }
}