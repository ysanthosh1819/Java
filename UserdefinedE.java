class InvalidValueException extends RuntimeException {
    public InvalidValueException(String message) {
        super(message);
    }
}

public class UserdefinedE {
    public static void processData(int a, int b) {
        if (b == 0) {
            System.out.println("Attempting a built-in ArithmeticException...");
            int result = a / b;
            System.out.println("Result: " + result);
        }
        if (a < 0 || b < 0) {
            System.out.println("Attempting a user-defined InvalidValueException...");
            throw new InvalidValueException("Invalid values cannot be negative.");
        }
        System.out.println("No exceptions, values processed successfully.");
    }

    public static void main(String[] args) {
        try {
            processData(10, 0);
        } catch (ArithmeticException e) {
            System.out.println("Caught Build-in Exception: " + e.getMessage());
        } catch (InvalidValueException e) {
            System.out.println("Caught User-defined Exception: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Caught General Exception: " + e.getMessage());
        }
        System.out.println("Program continues after exception handling.");
    }
}
