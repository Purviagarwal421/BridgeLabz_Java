/*
 * Question: Demonstrate execution of finally after an exception.
 * Input: Divide 10 by 0
 * Output: Cannot divide by zero; Finally executed
 */
package ExceptionHandling;

public class Finally {
    public static void main(String[] args) {
        int divisor = 0;
        try { System.out.println(10 / divisor); }
        catch (ArithmeticException e) { System.out.println("Cannot divide by zero"); }
        finally {
            // This block executes when the try-catch completes normally or exceptionally.
            System.out.println("Finally executed");
        }
    }
}
