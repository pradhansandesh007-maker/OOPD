package week_4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Q10 {
    static String readFirstLine(String path) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            return br.readLine();
        }
    }

    public static void main(String[] args) {
        try {
            System.out.println(readFirstLine("missing.txt"));
        } catch (IOException e) {
            System.out.println("Handled in caller: " + e.getMessage());
        }
    }
}