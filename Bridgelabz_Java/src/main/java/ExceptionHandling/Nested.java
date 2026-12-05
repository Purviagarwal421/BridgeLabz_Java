/*
 * Question: Use nested try-catch blocks to handle different errors.
 * Input: Division by zero followed by invalid array index
 * Output: Inner exception; Outer exception
 */
package ExceptionHandling;

public class Nested {
    public static void main(String[] args) {
        try {
            try {
                int divisor = 0;
                System.out.println(10 / divisor);
            } catch (ArithmeticException e) {
                // Handle the arithmetic error inside the nested block.
                System.out.println("Inner exception");
            }
            int[] numbers = {1, 2};
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            // Handle the array error in the outer block.
            System.out.println("Outer exception");
        }
    }
}
