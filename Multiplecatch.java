public class Multiplecatch {
    public static void main(String[] args) {
        try {
            int[] numbers = { 1, 2, 3 };
            System.out.println(numbers[3]);
            int result = 10 / 0;

            String text = "abc";
            int num = Integer.parseInt(text);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of bounds: " + e.getMessage());

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero: " + e.getMessage());

        } catch (NumberFormatException e) {
            System.out.println("Invalid data type conversion: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }

        System.out.println("Program execution continues after the try-catch block.....");
    }
}