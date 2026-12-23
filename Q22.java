package week_4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Q22 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter filename: ");
            String name = sc.nextLine().trim();
            try (Scanner file = new Scanner(new File(name))) {
                while (file.hasNextLine()) {
                    System.out.println(file.nextLine());
                }
            } catch (FileNotFoundException e) {
                System.out.println("File not found or cannot be opened: " + name);
            }
        }
    }
}