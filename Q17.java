package week_4;

class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) { super(message); }
}

public class Q17 {
    static void withdraw(double balance, double amount) throws InsufficientBalanceException {
        if (amount > balance) throw new InsufficientBalanceException("Insufficient balance");
        System.out.println("Remaining: " + (balance - amount));
    }

    public static void main(String[] args) {
        try {
            withdraw(500, 800);
        } catch (InsufficientBalanceException e) {
            System.out.println("Checked: " + e.getMessage());
        }

        try {
            Object o = "text";
            Integer n = (Integer) o;
        } catch (ClassCastException e) {
            System.out.println("Unchecked: ClassCastException");
        }
    }
}