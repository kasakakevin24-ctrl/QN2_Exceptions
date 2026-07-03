import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {

    // --- Part (a) Method ---
    static int mystery() {
        try {
            System.out.println("A");
            return 1;
        } catch (Exception e) {
            System.out.println("B");
            return 2;
        } finally {
            System.out.println("C");
        }
    }

    // --- Part (b) Method ---
    static int risky(int x) {
        try {
            if (x == 0) throw new ArithmeticException();
            return 10 / x;
        } catch (ArithmeticException e) {
            System.out.println("caught");
            return -1;
        } finally {
            System.out.println("done");
        }
    }

    // --- Part (c) Method ---
    static void withdraw(double amount) throws InsufficientFundsException {
        double balance = 50000; // Sample student account balance
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds! Your balance is UGX " + balance);
        }
        System.out.println("Withdrawal of UGX " + amount + " successful!");
    }

    // --- Part (d) Method using try-with-resources ---
    static void readNotificationFile() {
        try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
            String line = br.readLine();
            System.out.println("File Content: " + line);
        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }

    // --- Main Execution ---
    public static void main(String[] args) {
        System.out.println("--- Testing Part (a): mystery() ---");
        System.out.println("Value returned to caller: " + mystery());
        System.out.println();

        System.out.println("--- Testing Part (b): risky(0) ---");
        System.out.println("Returned: " + risky(0));
        System.out.println();

        System.out.println("--- Testing Part (b): risky(2) ---");
        System.out.println("Returned: " + risky(2));
        System.out.println();

        System.out.println("--- Testing Part (c): Custom Exception ---");
        try {
            withdraw(65000); // Intentionally higher than 50,000 to force the error
        } catch (InsufficientFundsException e) {
            System.out.println("Caught Custom Exception: " + e.getMessage());
        }
        System.out.println();

        System.out.println("--- Testing Part (d): Try-With-Resources ---");
        readNotificationFile();
    }
}