/*
 * Question: Handle different exception types using separate catch blocks.
 * Input: abc and 0
 * Output: Invalid number; Cannot divide by zero
 */
package ExceptionHandling;

public class MultipleCatch {
    static void process(String input) {
        try {
            // Parsing and division can fail for different reasons.
            int number = Integer.parseInt(input);
            System.out.println(10 / number);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number");
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
    }
    public static void main(String[] args) {
        process("abc");
        process("0");
    }
}
