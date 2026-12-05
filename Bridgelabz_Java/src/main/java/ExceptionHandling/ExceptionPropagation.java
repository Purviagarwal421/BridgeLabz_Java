/*
 * Question: Demonstrate propagation through multiple method calls.
 * Input: Division by zero in method three
 * Output: Caught in main
 */
package ExceptionHandling;

public class ExceptionPropagation {
    static void first() { second(); }
    static void second() { third(); }
    static void third() {
        // The exception travels back through the calling methods.
        int divisor = 0;
        System.out.println(10 / divisor);
    }
    public static void main(String[] args) {
        try { first(); }
        catch (ArithmeticException e) { System.out.println("Caught in main"); }
    }
}
