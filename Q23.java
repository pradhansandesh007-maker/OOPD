package week_4;

class InvalidNameException extends Exception {
    InvalidNameException(String m) { super(m); }
}

class InvalidMarksException extends Exception {
    InvalidMarksException(String m) { super(m); }
}

public class Q23 {
    static void register(String name, int marks)
            throws InvalidNameException, InvalidMarksException {
        if (name.isBlank()) throw new InvalidNameException("Name cannot be empty");
        if (marks < 0 || marks > 100) throw new InvalidMarksException("Invalid marks: " + marks);
        System.out.println("Registered: " + name);
    }

    static void attempt(String name, int marks) {
        try {
            register(name, marks);
        } catch (InvalidNameException e) {
            System.out.println("Name error: " + e.getMessage());
        } catch (InvalidMarksException e) {
            System.out.println("Marks error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        attempt("Asha", 85);
        attempt("", 50);
        attempt("Ravi", 150);
    }
}