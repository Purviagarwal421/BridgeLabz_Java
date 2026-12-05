/*
 * Question: Demonstrate throw and throws with a checked exception.
 * Input: Negative value -5
 * Output: Negative value not allowed
 */
package ExceptionHandling;

public class ThrowsThrow {
    // throws declares the exception; throw creates and raises it.
    static void validate(int value) throws Exception {
        if (value < 0) throw new Exception("Negative value not allowed");
    }
    public static void main(String[] args) {
        try { validate(-5); }
        catch (Exception e) { System.out.println(e.getMessage()); }
    }
}
